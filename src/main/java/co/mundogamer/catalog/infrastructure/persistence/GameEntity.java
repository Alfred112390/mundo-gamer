package co.mundogamer.catalog.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "catalog_games", schema = "public")
class GameEntity {

    @Id
    @Column(nullable = false, columnDefinition = "text")
    private String slug;

    @Column(nullable = false, columnDefinition = "text")
    private String title;

    @Column(nullable = false, columnDefinition = "text")
    private String description;

    protected GameEntity() {
    }

    GameEntity(String slug, String title, String description) {
        this.slug = slug;
        this.title = title;
        this.description = description;
    }

    String getSlug() {
        return slug;
    }

    String getTitle() {
        return title;
    }

    String getDescription() {
        return description;
    }
}
