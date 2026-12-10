package co.mundogamer.catalog.application;

import co.mundogamer.catalog.application.port.out.GameCatalog;
import co.mundogamer.catalog.domain.Game;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class CatalogServiceTest {

    private final GameCatalog repository = mock(GameCatalog.class);
    private final CatalogService catalog = new CatalogService(repository);

    @Test
    void listsGamesInSlugOrder() {
        Game first = new Game("fixture-a", "Test A", "Test description");
        Game second = new Game("fixture-b", "Test B", "Test description");
        when(repository.findAll()).thenReturn(List.of(second, first));

        assertThat(catalog.listGames()).containsExactly(first, second);
    }

    @Test
    void findsGameByExactSlug() {
        Game game = new Game("fixture", "Test title", "Test description");
        when(repository.findBySlug(game.slug())).thenReturn(Optional.of(game));

        assertThat(catalog.findGame(game.slug())).contains(game);
    }

    @Test
    void returnsEmptyWhenGameIsAbsent() {
        when(repository.findBySlug("absent")).thenReturn(Optional.empty());

        assertThat(catalog.findGame("absent")).isEmpty();
    }

    @Test
    void rejectsInvalidSlugBeforeQueryingRepository() {
        assertThatThrownBy(() -> catalog.findGame("Invalid"))
                .isInstanceOf(Game.InvalidSlugException.class);
        verifyNoInteractions(repository);
    }
}
