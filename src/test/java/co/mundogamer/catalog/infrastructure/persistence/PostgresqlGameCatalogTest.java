package co.mundogamer.catalog.infrastructure.persistence;

import co.mundogamer.catalog.domain.Game;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PostgresqlGameCatalogTest {

    private final GameJpaRepository repository = mock(GameJpaRepository.class);
    private final PostgresqlGameCatalog catalog = new PostgresqlGameCatalog(repository);
    private final GameEntity fixture = new GameEntity("fixture", "Test title", "Test description");

    @Test
    void mapsJpaRowsToDomainGames() {
        when(repository.findAll()).thenReturn(List.of(fixture));

        assertThat(catalog.findAll())
                .containsExactly(new Game("fixture", "Test title", "Test description"));
    }

    @Test
    void mapsTheRowFoundBySlug() {
        when(repository.findById("fixture")).thenReturn(Optional.of(fixture));

        assertThat(catalog.findBySlug("fixture"))
                .contains(new Game("fixture", "Test title", "Test description"));
    }

    @Test
    void returnsEmptyWhenSlugDoesNotExist() {
        when(repository.findById("absent")).thenReturn(Optional.empty());

        assertThat(catalog.findBySlug("absent")).isEmpty();
    }
}
