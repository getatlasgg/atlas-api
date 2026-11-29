package be.esmay.atlas.api.settings;

import java.util.Optional;

/**
 * A secret's value, see {@link Kind#secret()}.
 *
 * @param required whether the panel refuses to leave it without a secret
 */
public record SecretKind(boolean required) implements Kind<Optional<String>> {

    /**
     * The same kind, refusing to leave it without a secret.
     *
     * @return the kind
     */
    public SecretKind require() {
        return new SecretKind(true);
    }

    @Override
    public Optional<String> defaultValue() {
        return Optional.empty();
    }

    @Override
    public boolean accepts(Optional<String> value) {
        return value != null && (value.isPresent() || !this.required);
    }

    @Override
    public Optional<Optional<String>> parse(String text) {
        return Optional.of(Optional.of(text).filter(secret -> !secret.isEmpty()));
    }
}
