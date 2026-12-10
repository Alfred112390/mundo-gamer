package co.mundogamer.catalog.infrastructure.persistence;

import co.mundogamer.catalog.application.port.out.GameCatalog;
import co.mundogamer.catalog.domain.Game;

import java.util.List;
import java.util.Optional;

public final class EmptyGameCatalog implements GameCatalog {

    @Override
    public List<Game> findAll() {
        return List.of();
    }

    @Override
    public Optional<Game> findBySlug(String slug) {
        return Optional.empty();
    }
}
