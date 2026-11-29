package be.esmay.atlas.api.settings;

import java.util.Objects;
import java.util.Optional;

/**
 * On or off, see {@link Kind#toggle(boolean)}.
 *
 * @param defaultValue the value when nothing sets one
 */
public record ToggleKind(Boolean defaultValue) implements Kind<Boolean> {

    /**
     * Checks the default.
     *
     * @throws NullPointerException when the default is null
     */
    public ToggleKind {
        Objects.requireNonNull(defaultValue, "defaultValue");
    }

    @Override
    public boolean accepts(Boolean value) {
        return value != null;
    }

    @Override
    public Optional<Boolean> parse(String text) {
        return switch (text) {
            case "true" -> Optional.of(true);
            case "false" -> Optional.of(false);
            default -> Optional.empty();
        };
    }
}
