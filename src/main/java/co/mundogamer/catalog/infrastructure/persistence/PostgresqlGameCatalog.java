package co.mundogamer.catalog.infrastructure.persistence;

import co.mundogamer.catalog.application.port.out.GameCatalog;
import co.mundogamer.catalog.domain.Game;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("postgresql")
class PostgresqlGameCatalog implements GameCatalog {

    private final GameJpaRepository repository;

    PostgresqlGameCatalog(GameJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Game> findAll() {
        return repository.findAll().stream().map(this::toGame).toList();
    }

    @Override
    public Optional<Game> findBySlug(String slug) {
        return repository.findById(slug).map(this::toGame);
    }

    private Game toGame(GameEntity entity) {
        return new Game(entity.getSlug(), entity.getTitle(), entity.getDescription());
    }
}
