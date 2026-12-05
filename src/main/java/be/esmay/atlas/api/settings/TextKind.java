package be.esmay.atlas.api.settings;

import java.util.Objects;
import java.util.Optional;

/**
 * Text, see {@link Kind#text(String)}.
 *
 * @param defaultValue the value when nothing sets one
 * @param maxLength the most characters, 1 to 4096
 * @param required whether an empty value is refused, while the default
 *     may stay empty for people to fill in
 * @param match the expression a non-empty value matches, if any
 */
public record TextKind(String defaultValue, int maxLength, boolean required, Optional<Setting.Match> match) implements Kind<String> {

    static final int LONGEST_DEFAULT = 256;

    /**
     * Checks the rules and the default against them.
     *
     * @throws IllegalArgumentException when the length is outside 1 to 4096
     *     or the default breaks a rule
     */
    public TextKind {
        Objects.requireNonNull(defaultValue, "defaultValue");
        Objects.requireNonNull(match, "match");

        if (maxLength < 1 || maxLength > 4096) {
            throw new IllegalArgumentException("a text holds 1 to 4096 characters at most");
        }

        if (!TextKind.follows(defaultValue, maxLength, false, match)) {
            throw new IllegalArgumentException("the default breaks the text's rules");
        }
    }

    /**
     * The same kind, refusing an empty value.
     *
     * @return the kind
     */
    public TextKind require() {
        return new TextKind(this.defaultValue, this.maxLength, true, this.match);
    }

    /**
     * The same kind with another longest length.
     *
     * @param most the most characters, 1 to 4096
     * @return the kind
     */
    public TextKind maxLength(int most) {
        return new TextKind(this.defaultValue, most, this.required, this.match);
    }

    /**
     * The same kind, where a non-empty value matches an expression.
     *
     * @param rule the expression and how people read it
     * @return the kind
     */
    public TextKind matching(Setting.Match rule) {
        return new TextKind(this.defaultValue, this.maxLength, this.required, Optional.of(rule));
    }

    @Override
    public boolean accepts(String value) {
        return value != null && TextKind.follows(value, this.maxLength, this.required, this.match);
    }

    @Override
    public Optional<String> parse(String text) {
        return Optional.of(text);
    }

    private static boolean follows(String value, int maxLength, boolean required, Optional<Setting.Match> match) {
        if (value.isEmpty()) {
            return !required;
        }

        return value.length() <= maxLength && !value.contains("\n") && match.map(rule -> rule.matches(value)).orElse(true);
    }
}
