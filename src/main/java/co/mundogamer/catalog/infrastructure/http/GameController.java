package co.mundogamer.catalog.infrastructure.http;

import co.mundogamer.catalog.application.port.in.QueryCatalog;
import co.mundogamer.catalog.domain.Game;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/games")
class GameController {

    private final QueryCatalog catalog;

    GameController(QueryCatalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping
    List<GameResponse> list() {
        return catalog.listGames().stream().map(GameResponse::from).toList();
    }

    @GetMapping("/{slug}")
    ResponseEntity<GameResponse> detail(@PathVariable String slug) {
        return ResponseEntity.of(catalog.findGame(slug).map(GameResponse::from));
    }

    record GameResponse(String slug, String title, String description) {
        private static GameResponse from(Game game) {
            return new GameResponse(game.slug(), game.title(), game.description());
        }
    }
}
