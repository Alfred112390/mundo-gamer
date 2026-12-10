package co.mundogamer.catalog.domain;

import java.util.regex.Pattern;

public record Game(String slug, String title, String description) {

    private static final Pattern SLUG_PATTERN = Pattern.compile("[a-z0-9]+(?:-[a-z0-9]+)*");

    public Game {
        validateSlug(slug);
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Game title is required");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Game description is required");
        }
    }

    public static void validateSlug(String slug) {
        if (slug == null || !SLUG_PATTERN.matcher(slug).matches()) {
            throw new InvalidSlugException();
        }
    }

    public static final class InvalidSlugException extends IllegalArgumentException {
        private InvalidSlugException() {
            super("Use lowercase ASCII letters and digits separated by single hyphens");
        }
    }
}
