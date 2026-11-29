package be.esmay.atlas.api.settings;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.regex.PatternSyntaxException;

/**
 * A setting a plugin declares, which the Atlas panel shows and people set for
 * the network, a group or one server. The nearest level that sets a value
 * wins: the server, then its group, then the network, then the default.
 *
 * @param key the key the plugin reads it by, 1 to 64 lowercase letters,
 *     digits, dots, dashes or underscores, starting with a letter
 * @param label the name the panel shows
 * @param description the line the panel shows under the name, if any
 * @param levels where people may set it
 * @param kind what the value holds and the rules it follows
 * @param <T> the type a plugin reads
 */
public record Setting<T>(String key, Label label, Optional<Label> description, Set<Level> levels, Kind<T> kind) {

    /**
     * Checks the parts.
     *
     * @throws IllegalArgumentException when the key does not match its rule
     *     or no level is given
     */
    public Setting {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(label, "label");
        Objects.requireNonNull(description, "description");
        Objects.requireNonNull(kind, "kind");

        if (!key.matches("[a-z][a-z0-9_.-]{0,63}")) {
            throw new IllegalArgumentException("a setting key holds 1 to 64 lowercase letters, digits, dots, dashes or underscores, starting with a letter");
        }

        if (levels.isEmpty()) {
            throw new IllegalArgumentException("a setting is set on at least one level");
        }

        levels = Set.copyOf(levels);
    }

    /**
     * A setting with no description that may be set on every level.
     *
     * @param key the key the plugin reads it by
     * @param label the name the panel shows
     * @param kind what the value holds
     * @param <T> the type a plugin reads
     * @return the setting
     */
    public static <T> Setting<T> of(String key, Label label, Kind<T> kind) {
        return new Setting<>(key, label, Optional.empty(), EnumSet.allOf(Level.class), kind);
    }

    /**
     * The same setting with a line the panel shows under its name.
     *
     * @param description the line, in English and Dutch
     * @return the described setting
     */
    public Setting<T> describedAs(Label description) {
        return new Setting<>(this.key, this.label, Optional.of(description), this.levels, this.kind);
    }

    /**
     * The same setting, set only on the given levels.
     *
     * @param allowed where people may set it
     * @return the setting with those levels
     * @throws IllegalArgumentException when no level is given
     */
    public Setting<T> at(Level... allowed) {
        return new Setting<>(this.key, this.label, this.description, Set.copyOf(Arrays.asList(allowed)), this.kind);
    }

    /**
     * Text in English and Dutch, each 1 to 200 characters.
     *
     * @param english the English text
     * @param dutch the Dutch text
     */
    public record Label(String english, String dutch) {

        /**
         * Checks both texts.
         *
         * @throws IllegalArgumentException when a text is blank or longer
         *     than 200 characters
         */
        public Label {
            Label.check(english);
            Label.check(dutch);
        }

        /**
         * The same as the constructor.
         *
         * @param english the English text
         * @param dutch the Dutch text
         * @return the label
         */
        public static Label of(String english, String dutch) {
            return new Label(english, dutch);
        }

        private static void check(String text) {
            if (text == null || text.isBlank() || text.length() > 200) {
                throw new IllegalArgumentException("a label holds 1 to 200 characters");
            }
        }
    }

    /**
     * Where people may set a setting.
     */
    public enum Level {

        /**
         * Settings › Network › Plugins, for every server.
         */
        NETWORK,

        /**
         * A group's Plugins page, for its servers.
         */
        GROUP,

        /**
         * A server's Plugins page, for that server only.
         */
        SERVER
    }

    /**
     * A regular expression a whole value matches, with the rule as people
     * read it in the panel, such as "Starts with /".
     *
     * @param expression the expression, which the panel and the plugin both
     *     check, so it keeps to syntax Java and Go share
     * @param label the rule as people read it
     */
    public record Match(String expression, Label label) {

        /**
         * Checks the expression.
         *
         * @throws IllegalArgumentException when it is blank, longer than 256
         *     characters or not a valid expression
         */
        public Match {
            Objects.requireNonNull(label, "label");

            if (expression == null || expression.isBlank() || expression.length() > 256) {
                throw new IllegalArgumentException("an expression holds 1 to 256 characters");
            }

            try {
                java.util.regex.Pattern.compile(expression);
            } catch (PatternSyntaxException invalid) {
                throw new IllegalArgumentException("the expression does not compile", invalid);
            }
        }

        /**
         * Whether a whole value matches.
         *
         * @param value the value
         * @return true when it matches
         */
        public boolean matches(String value) {
            return value.matches(this.expression);
        }
    }

    /**
     * One option of a {@link ChoiceKind}.
     *
     * @param value what the plugin reads, 1 to 64 lowercase letters, digits,
     *     dots, dashes or underscores, starting with a letter or digit
     * @param label what the panel shows
     */
    public record Option(String value, Label label) {

        /**
         * Checks the value.
         *
         * @throws IllegalArgumentException when it does not match its rule
         */
        public Option {
            Objects.requireNonNull(label, "label");

            if (value == null || !value.matches("[a-z0-9][a-z0-9_.-]{0,63}")) {
                throw new IllegalArgumentException("an option holds 1 to 64 lowercase letters, digits, dots, dashes or underscores");
            }
        }

        /**
         * The same as the constructor.
         *
         * @param value what the plugin reads
         * @param label what the panel shows
         * @return the option
         */
        public static Option of(String value, Label label) {
            return new Option(value, label);
        }
    }
}
