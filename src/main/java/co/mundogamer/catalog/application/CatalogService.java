package co.mundogamer.catalog.application;

import co.mundogamer.catalog.application.port.in.QueryCatalog;
import co.mundogamer.catalog.application.port.out.GameCatalog;
import co.mundogamer.catalog.domain.Game;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class CatalogService implements QueryCatalog {

    private final GameCatalog catalog;

    public CatalogService(GameCatalog catalog) {
        this.catalog = catalog;
    }

    @Override
    public List<Game> listGames() {
        return catalog.findAll().stream()
                .sorted(Comparator.comparing(Game::slug))
                .toList();
    }

    @Override
    public Optional<Game> findGame(String slug) {
        Game.validateSlug(slug);
        return catalog.findBySlug(slug);
    }
}
