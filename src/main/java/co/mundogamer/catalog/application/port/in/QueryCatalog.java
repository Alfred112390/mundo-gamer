package co.mundogamer.catalog.application.port.in;

import co.mundogamer.catalog.domain.Game;

import java.util.List;
import java.util.Optional;

public interface QueryCatalog {

    List<Game> listGames();

    Optional<Game> findGame(String slug);
}
