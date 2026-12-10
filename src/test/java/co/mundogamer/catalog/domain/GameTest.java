package co.mundogamer.catalog.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GameTest {

    @Test
    void storesValidCatalogMetadata() {
        Game game = new Game("fixture-2", "Test title", "Test description");
        assertThat(game.slug()).isEqualTo("fixture-2");
        assertThat(game.title()).isEqualTo("Test title");
        assertThat(game.description()).isEqualTo("Test description");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"UPPER", "-leading", "trailing-", "double--dash", "has spaces", "ñ"})
    void rejectsInvalidSlugs(String slug) {
        assertThatThrownBy(() -> new Game(slug, "Test title", "Test description"))
                .isInstanceOf(Game.InvalidSlugException.class);
    }

    @Test
    void requiresTitleAndDescription() {
        assertThatIllegalArgumentException().isThrownBy(() -> new Game("fixture", " ", "Test description"));
        assertThatIllegalArgumentException().isThrownBy(() -> new Game("fixture", "Test title", null));
    }
}
