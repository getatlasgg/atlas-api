package be.esmay.atlas.api.settings;

import java.util.Objects;
import java.util.Optional;

/**
 * A whole number, see {@link Kind#number(long, long, long)}.
 *
 * @param defaultValue the value when nothing sets one
 * @param min the lowest value
 * @param max the highest value
 */
public record NumberKind(Long defaultValue, long min, long max) implements Kind<Long> {

    /**
     * Checks the range and the default.
     *
     * @throws IllegalArgumentException when the default lies outside the
     *     range
     * @throws NullPointerException when the default is null
     */
    public NumberKind {
        Objects.requireNonNull(defaultValue, "defaultValue");

        if (min > defaultValue || defaultValue > max) {
            throw new IllegalArgumentException("the default lies between min and max");
        }
    }

    @Override
    public boolean accepts(Long value) {
        return value != null && this.min <= value && value <= this.max;
    }

    @Override
    public Optional<Long> parse(String text) {
        try {
            return Optional.of(Long.parseLong(text));
        } catch (NumberFormatException unreadable) {
            return Optional.empty();
        }
    }
}
