package be.esmay.atlas.api.settings;

import be.esmay.atlas.api.event.Subscription;
import java.util.function.Consumer;

/**
 * The settings one plugin declared with {@code atlas.settings(...)}. Values
 * arrive from the panel when the server starts and whenever someone saves a
 * change, without a restart.
 */
public interface Settings {

    /**
     * The value a setting has now: the nearest level that sets one, or its
     * default until the panel sends values.
     *
     * @param setting one of the settings this plugin declared
     * @param <T> the type the setting holds
     * @return the value
     * @throws IllegalArgumentException when the setting is not one of this
     *     plugin's
     */
    <T> T value(Setting<T> setting);

    /**
     * Listens for a new value. The listener runs on Atlas's own thread, so it
     * hands slow work to the platform's scheduler.
     *
     * @param setting one of the settings this plugin declared
     * @param listener receives each new value
     * @param <T> the type the setting holds
     * @return the subscription, which ends when it is closed
     * @throws IllegalArgumentException when the setting is not one of this
     *     plugin's
     */
    <T> Subscription onChange(Setting<T> setting, Consumer<? super T> listener);
}
