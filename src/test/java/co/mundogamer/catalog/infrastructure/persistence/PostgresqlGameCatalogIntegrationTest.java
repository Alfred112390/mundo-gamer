package co.mundogamer.catalog.infrastructure.persistence;

import co.mundogamer.catalog.application.port.out.GameCatalog;
import co.mundogamer.catalog.domain.Game;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@ActiveProfiles("postgresql")
@EnabledIfEnvironmentVariable(named = "MG_DB_URL", matches = ".+")
class PostgresqlGameCatalogIntegrationTest {

    @Autowired
    private GameCatalog catalog;

    @Autowired
    private JdbcTemplate runtimeJdbc;

    @Autowired
    private Environment environment;

    @Test
    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    void listsAndFindsGamesUsingRuntimeRole() {
        assertThat(runtimeJdbc.queryForObject("SELECT current_user", String.class))
                .isEqualTo("mundo_gamer_runtime");
        var expected = runtimeJdbc.query("""
                SELECT slug, title, description FROM public.catalog_games
                """, (row, index) -> new Game(row.getString("slug"), row.getString("title"),
                row.getString("description")));

        assertThat(catalog).isInstanceOf(PostgresqlGameCatalog.class);
        assertThat(catalog.findAll()).containsExactlyInAnyOrderElementsOf(expected);
        for (Game game : expected) {
            assertThat(catalog.findBySlug(game.slug())).contains(game);
        }
        assertThat(catalog.findBySlug("test-" + UUID.randomUUID())).isEmpty();
    }

    @Test
    void verifiesMigrationAndRollsBackARealWriteAndRead() throws SQLException {
        String slug = "test-" + UUID.randomUUID();
        String title = "Integration test fixture";
        String description = "Temporary row rolled back by the test";
        try (var connection = DriverManager.getConnection(
                environment.getRequiredProperty("spring.flyway.url"),
                environment.getRequiredProperty("spring.flyway.user"),
                environment.getRequiredProperty("spring.flyway.password"))) {
            connection.setAutoCommit(false);
            try {
                try (var statement = connection.createStatement();
                     var row = statement.executeQuery("SELECT current_user")) {
                    assertThat(row.next()).isTrue();
                    assertThat(row.getString(1)).isEqualTo("mundo_gamer_migrator");
                }
                try (var statement = connection.createStatement();
                     var row = statement.executeQuery("""
                             SELECT success FROM public.flyway_schema_history
                             WHERE version = '1' AND script = 'V1__create_catalog_games.sql'
                             """)) {
                    assertThat(row.next()).isTrue();
                    assertThat(row.getBoolean("success")).isTrue();
                }
                try (var insert = connection.prepareStatement("""
                        INSERT INTO public.catalog_games (slug, title, description) VALUES (?, ?, ?)
                        """)) {
                    insert.setString(1, slug);
                    insert.setString(2, title);
                    insert.setString(3, description);
                    assertThat(insert.executeUpdate()).isEqualTo(1);
                }
                try (var select = connection.prepareStatement("""
                        SELECT title, description FROM public.catalog_games WHERE slug = ?
                        """)) {
                    select.setString(1, slug);
                    try (var row = select.executeQuery()) {
                        assertThat(row.next()).isTrue();
                        assertThat(row.getString("title")).isEqualTo(title);
                        assertThat(row.getString("description")).isEqualTo(description);
                    }
                }
            } finally {
                connection.rollback();
            }
        }
        assertThat(catalog.findBySlug(slug)).isEmpty();
    }
}
