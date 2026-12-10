package co.mundogamer.catalog.infrastructure.http;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CatalogEndpointTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void servesEmptyCatalogWithDefaultAdapter() throws Exception {
        mvc.perform(get("/api/v1/games"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().json("[]"));
    }

    @Test
    void returnsNotFoundForAbsentGame() throws Exception {
        mvc.perform(get("/api/v1/games/absent"))
                .andExpect(status().isNotFound());
    }

    @Test
    void returnsBadRequestForInvalidSlug() throws Exception {
        mvc.perform(get("/api/v1/games/Invalid"))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void keepsWritesAndNestedPathsPrivate() throws Exception {
        mvc.perform(post("/api/v1/games")).andExpect(status().isForbidden());
        mvc.perform(get("/api/v1/games/fixture/private")).andExpect(status().isForbidden());
    }
}
