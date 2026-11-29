package be.esmay.atlas.api.settings;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * One of a list of options, see {@link Kind#choice(String, List)}.
 *
 * @param defaultValue the option's value when nothing sets one
 * @param options the options, in the order the panel shows them
 */
public record ChoiceKind(String defaultValue, List<Setting.Option> options) implements Kind<String> {

    /**
     * Checks the options and the default.
     *
     * @throws IllegalArgumentException when there are fewer than 2 or more
     *     than 32 options, two share a value, or the default is none of them
     */
    public ChoiceKind {
        Objects.requireNonNull(defaultValue, "defaultValue");
        options = List.copyOf(options);

        if (options.size() < 2 || options.size() > 32) {
            throw new IllegalArgumentException("a choice has 2 to 32 options");
        }

        if (options.stream().map(Setting.Option::value).distinct().count() != options.size()) {
            throw new IllegalArgumentException("each option has its own value");
        }

        if (options.stream().noneMatch(option -> option.value().equals(defaultValue))) {
            throw new IllegalArgumentException("the default is one of the options");
        }
    }

    @Override
    public boolean accepts(String value) {
        return this.options.stream().anyMatch(option -> option.value().equals(value));
    }

    @Override
    public Optional<String> parse(String text) {
        return Optional.of(text);
    }
}
