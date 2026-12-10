package co.mundogamer.catalog.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface GameJpaRepository extends JpaRepository<GameEntity, String> {
}
