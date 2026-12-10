package co.mundogamer.catalog.infrastructure.http;

import co.mundogamer.catalog.application.port.out.GameCatalog;
import co.mundogamer.catalog.domain.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PopulatedCatalogEndpointTest {

    private static final String GAME_JSON = """
            {"slug":"fixture","title":"Test title","description":"Test description"}
            """;

    @Autowired
    private MockMvc mvc;

    @MockitoBean(enforceOverride = true)
    private GameCatalog repository;

    @BeforeEach
    void setUp() {
        Game fixture = new Game("fixture", "Test title", "Test description");
        when(repository.findAll()).thenReturn(List.of(fixture));
        when(repository.findBySlug(fixture.slug())).thenReturn(Optional.of(fixture));
    }

    @Test
    void exposesGameInList() throws Exception {
        mvc.perform(get("/api/v1/games"))
                .andExpect(status().isOk())
                .andExpect(content().json("[" + GAME_JSON + "]"));
    }

    @Test
    void exposesGameDetail() throws Exception {
        mvc.perform(get("/api/v1/games/fixture"))
                .andExpect(status().isOk())
                .andExpect(content().json(GAME_JSON));
    }
}
