package be.esmay.atlas.api.settings;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

/**
 * What a setting's value holds and the rules it follows. The panel checks
 * every rule before it saves, and the plugin reads the default for a value
 * that breaks one.
 *
 * @param <T> the type a plugin reads
 */
public sealed interface Kind<T> permits TextKind, NumberKind, ToggleKind, ChoiceKind, ListKind, DurationKind, SecretKind {

    /**
     * Text of at most 256 characters, empty allowed.
     *
     * @param defaultValue the value when nothing sets one
     * @return the kind
     */
    static TextKind text(String defaultValue) {
        return new TextKind(defaultValue, TextKind.LONGEST_DEFAULT, false, Optional.empty());
    }

    /**
     * A whole number from {@code min} to {@code max}. The panel shows the
     * range beside the field.
     *
     * @param defaultValue the value when nothing sets one
     * @param min the lowest value
     * @param max the highest value
     * @return the kind
     */
    static NumberKind number(long defaultValue, long min, long max) {
        return new NumberKind(defaultValue, min, max);
    }

    /**
     * On or off.
     *
     * @param defaultValue the value when nothing sets one
     * @return the kind
     */
    static ToggleKind toggle(boolean defaultValue) {
        return new ToggleKind(defaultValue);
    }

    /**
     * One of 2 to 32 options. The panel shows up to four side by side and
     * more in a list.
     *
     * @param defaultValue the option's value when nothing sets one
     * @param options the options, in the order the panel shows them
     * @return the kind
     */
    static ChoiceKind choice(String defaultValue, List<Setting.Option> options) {
        return new ChoiceKind(defaultValue, options);
    }

    /**
     * A list of up to 64 texts of at most 128 characters each.
     *
     * @param defaultValue the items when nothing sets them
     * @return the kind
     */
    static ListKind list(List<String> defaultValue) {
        return new ListKind(defaultValue, ListKind.MOST_DEFAULT, ListKind.LONGEST_DEFAULT, Optional.empty());
    }

    /**
     * A length of time in whole seconds, from {@code min} to {@code max}.
     *
     * @param defaultValue the value when nothing sets one
     * @param min the shortest value
     * @param max the longest value
     * @return the kind
     */
    static DurationKind duration(Duration defaultValue, Duration min, Duration max) {
        return new DurationKind(defaultValue, min, max);
    }

    /**
     * The value of a secret from the panel's Secrets. People pick the
     * secret, and the plugin reads what it holds.
     *
     * @return the kind, empty until a secret is picked
     */
    static SecretKind secret() {
        return new SecretKind(false);
    }

    /**
     * The value when nothing sets one.
     *
     * @return the default
     */
    T defaultValue();

    /**
     * Whether a value follows every rule of this kind.
     *
     * @param value the value
     * @return true when it does
     */
    boolean accepts(T value);

    /**
     * Reads a value from the text the panel sends: a number or a duration in
     * decimal seconds, a toggle as {@code true} or {@code false}, a list as
     * its items on separate lines, and a secret as what it holds.
     *
     * @param text the text
     * @return the value, or empty when the text holds none of this kind
     */
    Optional<T> parse(String text);
}
