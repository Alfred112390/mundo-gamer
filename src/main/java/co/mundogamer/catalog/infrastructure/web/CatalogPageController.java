package co.mundogamer.catalog.infrastructure.web;

import co.mundogamer.catalog.application.port.in.QueryCatalog;
import co.mundogamer.catalog.domain.Game;
import co.mundogamer.catalog.domain.Game.InvalidSlugException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

@Controller
class CatalogPageController {

    private final QueryCatalog catalog;

    CatalogPageController(QueryCatalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/")
    String home() {
        return "home";
    }

    @GetMapping("/juegos")
    String list(Model model) {
        model.addAttribute("games", catalog.listGames().stream().map(GameView::from).toList());
        return "catalog/list";
    }

    @GetMapping("/juegos/{slug}")
    ModelAndView detail(@PathVariable String slug) {
        return catalog.findGame(slug)
                .map(game -> new ModelAndView("catalog/detail", "game", GameView.from(game)))
                .orElseGet(() -> errorPage(HttpStatus.NOT_FOUND, "Juego no encontrado",
                        "Este juego no está disponible en el catálogo."));
    }

    @ExceptionHandler(InvalidSlugException.class)
    ModelAndView invalidSlug() {
        return errorPage(HttpStatus.BAD_REQUEST, "Dirección de juego inválida",
                "Abre una ficha desde el catálogo para consultar un juego.");
    }

    private ModelAndView errorPage(HttpStatus status, String title, String message) {
        var view = new ModelAndView("catalog/error");
        view.setStatus(status);
        view.addObject("title", title);
        view.addObject("message", message);
        return view;
    }

    record GameView(String slug, String title, String description) {
        private static GameView from(Game game) {
            return new GameView(game.slug(), game.title(), game.description());
        }
    }
}
