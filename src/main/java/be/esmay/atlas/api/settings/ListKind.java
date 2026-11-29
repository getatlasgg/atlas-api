package be.esmay.atlas.api.settings;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * A list of texts, see {@link Kind#list(List)}.
 *
 * @param defaultValue the items when nothing sets them
 * @param maxItems the most items, 1 to 256
 * @param maxItemLength the most characters of one item, 1 to 256
 * @param match the expression every item matches, if any
 */
public record ListKind(List<String> defaultValue, int maxItems, int maxItemLength, Optional<Setting.Match> match) implements Kind<List<String>> {

    static final int MOST_DEFAULT = 64;
    static final int LONGEST_DEFAULT = 128;

    /**
     * Checks the rules and the default against them.
     *
     * @throws IllegalArgumentException when a limit lies outside 1 to 256 or
     *     the default breaks a rule
     */
    public ListKind {
        defaultValue = List.copyOf(defaultValue);
        Objects.requireNonNull(match, "match");

        if (maxItems < 1 || maxItems > 256 || maxItemLength < 1 || maxItemLength > 256) {
            throw new IllegalArgumentException("a list holds 1 to 256 items of 1 to 256 characters at most");
        }

        if (!ListKind.follows(defaultValue, maxItems, maxItemLength, match)) {
            throw new IllegalArgumentException("the default breaks the list's rules");
        }
    }

    /**
     * The same kind with another most items.
     *
     * @param most the most items, 1 to 256
     * @return the kind
     */
    public ListKind maxItems(int most) {
        return new ListKind(this.defaultValue, most, this.maxItemLength, this.match);
    }

    /**
     * The same kind with another longest item.
     *
     * @param longest the most characters of one item, 1 to 256
     * @return the kind
     */
    public ListKind maxItemLength(int longest) {
        return new ListKind(this.defaultValue, this.maxItems, longest, this.match);
    }

    /**
     * The same kind, where every item matches an expression.
     *
     * @param rule the expression and how people read it
     * @return the kind
     */
    public ListKind matching(Setting.Match rule) {
        return new ListKind(this.defaultValue, this.maxItems, this.maxItemLength, Optional.of(rule));
    }

    @Override
    public boolean accepts(List<String> value) {
        return value != null && ListKind.follows(value, this.maxItems, this.maxItemLength, this.match);
    }

    @Override
    public Optional<List<String>> parse(String text) {
        return Optional.of(text.isEmpty() ? List.of() : List.of(text.split("\n", -1)));
    }

    private static boolean follows(List<String> items, int maxItems, int maxItemLength, Optional<Setting.Match> match) {
        return items.size() <= maxItems && items.stream().allMatch(item -> item != null && !item.isEmpty() && item.length() <= maxItemLength
                && !item.contains("\n") && match.map(rule -> rule.matches(item)).orElse(true));
    }
}
