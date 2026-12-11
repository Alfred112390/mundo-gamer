package co.mundogamer.catalog.infrastructure.web;

import co.mundogamer.catalog.application.port.out.GameCatalog;
import co.mundogamer.catalog.domain.Game;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CatalogPageTest {

    private static final Game GAME = new Game("2048", "2048", "Descripción <strong>de prueba</strong>.");

    @Autowired
    private MockMvc mvc;

    @MockitoBean(enforceOverride = true)
    private GameCatalog repository;

    @Test
    void rendersHomeWithNavigationAndStylesheet() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
                .andExpect(content().string(containsString("<title>MUNDO GAMER</title>")))
                .andExpect(content().string(containsString("href=\"/juegos\"")))
                .andExpect(content().string(containsString("href=\"/css/catalog.css\"")));
    }

    @Test
    void rendersCatalogCardWithEscapedDescription() throws Exception {
        when(repository.findAll()).thenReturn(List.of(GAME));

        mvc.perform(get("/juegos"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
                .andExpect(content().encoding("UTF-8"))
                .andExpect(content().string(containsString("href=\"/juegos/2048\"")))
                .andExpect(content().string(containsString("<h2>2048</h2>")))
                .andExpect(content().string(containsString("Descripción &lt;strong&gt;de prueba&lt;/strong&gt;.")))
                .andExpect(content().string(not(containsString("<strong>de prueba</strong>"))));
    }

    @Test
    void rendersEmptyCatalog() throws Exception {
        when(repository.findAll()).thenReturn(List.of());

        mvc.perform(get("/juegos"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Aún no hay juegos en el catálogo.")));
    }

    @Test
    void rendersDetailWithEscapedDescriptionAndBackLink() throws Exception {
        when(repository.findBySlug(GAME.slug())).thenReturn(Optional.of(GAME));

        mvc.perform(get("/juegos/2048"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
                .andExpect(content().string(containsString("DIVIS A — Fusión 2048")))
                .andExpect(content().string(containsString("data-board")))
                .andExpect(content().string(containsString("src=\"/js/fusion-2048.mjs\"")))
                .andExpect(content().string(containsString("Descripción &lt;strong&gt;de prueba&lt;/strong&gt;.")))
                .andExpect(content().string(containsString("Volver al catálogo")))
                .andExpect(content().string(containsString("href=\"/\"")));
    }

    @Test
    void keepsOtherGameDetailsFreeOfGameAssets() throws Exception {
        var other = new Game("otro-juego", "Otro juego", "Otra descripción");
        when(repository.findBySlug(other.slug())).thenReturn(Optional.of(other));

        mvc.perform(get("/juegos/otro-juego"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("<h1>Otro juego</h1>")))
                .andExpect(content().string(not(containsString("data-board"))))
                .andExpect(content().string(not(containsString("fusion-2048.mjs"))));
    }

    @Test
    void servesTheGameModuleWithJavaScriptMimeType() throws Exception {
        mvc.perform(get("/js/fusion-2048.mjs"))
                .andExpect(status().isOk())
                .andExpect(result -> org.junit.jupiter.api.Assertions.assertTrue(
                        List.of("text/javascript", "application/javascript").contains(result.getResponse().getContentType()),
                        () -> "Tipo MIME: " + result.getResponse().getContentType()));
    }

    @Test
    void rendersHtmlForInvalidSlug() throws Exception {
        mvc.perform(get("/juegos/Invalid"))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
                .andExpect(content().string(containsString("Dirección de juego inválida")));
    }

    @Test
    void rendersHtmlForAbsentGame() throws Exception {
        when(repository.findBySlug("ausente")).thenReturn(Optional.empty());

        mvc.perform(get("/juegos/ausente"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
                .andExpect(content().string(containsString("Juego no encontrado")));
    }

    @Test
    void servesCatalogStylesheet() throws Exception {
        mvc.perform(get("/css/catalog.css"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.valueOf("text/css")))
                .andExpect(content().string(containsString(".game-grid")));
    }

    @Test
    void deniesWritesAndOtherWebPaths() throws Exception {
        mvc.perform(post("/juegos")).andExpect(status().isForbidden());
        mvc.perform(get("/juegos/2048/extra")).andExpect(status().isForbidden());
        mvc.perform(get("/css/other.css")).andExpect(status().isForbidden());
    }
}
