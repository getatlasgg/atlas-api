package be.esmay.atlas.api.addon;

import java.util.Map;
import java.util.function.Consumer;

/**
 * Messages between an addon's Java half on this server and its Lua half on
 * the panel.
 */
public interface Game {

    /**
     * Sends a message to the addon's Lua half, which reads it with
     * {@code atlas.game.on(kind, fn)}.
     *
     * @param kind a name of letters, digits, dots, dashes and underscores
     * @param values strings, numbers, booleans, lists and maps, as JSON holds
     *     them, at most 64 KiB once encoded
     * @return false when the worker is away and the message was not sent
     * @throws IllegalArgumentException when the kind is not a name or the
     *     values do not fit
     */
    boolean send(String kind, Map<String, ?> values);

    /**
     * Runs the listener for each message of this kind the Lua half sends
     * with {@code atlas.game.send}.
     *
     * @param kind a name of letters, digits, dots, dashes and underscores
     * @param listener receives the values, decoded from JSON
     * @throws IllegalArgumentException when the kind is not a name
     */
    void on(String kind, Consumer<Map<String, Object>> listener);
}
