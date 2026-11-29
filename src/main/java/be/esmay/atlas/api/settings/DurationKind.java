package be.esmay.atlas.api.settings;

import java.time.Duration;
import java.util.Objects;
import java.util.Optional;

/**
 * A length of time, see {@link Kind#duration(Duration, Duration, Duration)}.
 *
 * @param defaultValue the value when nothing sets one
 * @param min the shortest value
 * @param max the longest value
 */
public record DurationKind(Duration defaultValue, Duration min, Duration max) implements Kind<Duration> {

    /**
     * Checks the range and the default.
     *
     * @throws IllegalArgumentException when a value is negative or not whole
     *     seconds, or the default lies outside the range
     */
    public DurationKind {
        Objects.requireNonNull(defaultValue, "defaultValue");
        Objects.requireNonNull(min, "min");
        Objects.requireNonNull(max, "max");

        if (!DurationKind.whole(min) || !DurationKind.whole(max) || !DurationKind.whole(defaultValue)) {
            throw new IllegalArgumentException("a duration is whole seconds, zero or more");
        }

        if (min.compareTo(defaultValue) > 0 || defaultValue.compareTo(max) > 0) {
            throw new IllegalArgumentException("the default lies between min and max");
        }
    }

    @Override
    public boolean accepts(Duration value) {
        return value != null && DurationKind.whole(value) && this.min.compareTo(value) <= 0 && value.compareTo(this.max) <= 0;
    }

    @Override
    public Optional<Duration> parse(String text) {
        try {
            return Optional.of(Duration.ofSeconds(Long.parseLong(text)));
        } catch (NumberFormatException unreadable) {
            return Optional.empty();
        }
    }

    private static boolean whole(Duration value) {
        return !value.isNegative() && value.getNano() == 0;
    }
}
