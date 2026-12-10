package co.mundogamer.catalog.application.port.out;

import co.mundogamer.catalog.domain.Game;

import java.util.List;
import java.util.Optional;

/** Read access to the curated games eligible for public display. */
public interface GameCatalog {

    List<Game> findAll();

    Optional<Game> findBySlug(String slug);
}
