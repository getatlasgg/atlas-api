package be.esmay.atlas.api.addon;

import java.util.Locale;
import java.util.Map;

/**
 * The messages the addon ships in {@code messages/}, written in MiniMessage.
 */
public interface Messages {

    /**
     * A message in a language, with its values filled in.
     *
     * @param locale the language to read, such as the player's locale; English when the addon has no text in it
     * @param key the message key, such as {@code votes.thanks}
     * @param values the values its {@code {name}} parts take, escaped so they add no MiniMessage tags
     * @return the MiniMessage text, or the key when no language holds it
     */
    String text(Locale locale, String key, Map<String, ?> values);

    /**
     * A message in English, with its values filled in.
     *
     * @param key the message key
     * @param values the values its {@code {name}} parts take
     * @return the MiniMessage text, or the key when the addon has no such message
     */
    default String text(String key, Map<String, ?> values) {
        return this.text(Locale.ENGLISH, key, values);
    }
}
