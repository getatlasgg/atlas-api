package be.esmay.atlas.api.addon;

import be.esmay.atlas.api.Atlas;
import be.esmay.atlas.api.settings.Setting;
import be.esmay.atlas.api.settings.Settings;
import java.nio.file.Path;
import java.util.List;

/**
 * What one addon reaches on the server that loaded it.
 */
public interface AddonContext {

    /**
     * The addon's id from {@code addon.toml}, such as
     * {@code author/discord-bridge}.
     *
     * @return the id
     */
    String id();

    /**
     * The addon's version from {@code addon.toml}.
     *
     * @return the version
     */
    String version();

    /**
     * Atlas on this server.
     *
     * @return the same instance other plugins see
     */
    Atlas atlas();

    /**
     * Declares the addon's settings under its own name and version, as
     * {@link Atlas#settings(String, String, List)} does for a plugin.
     *
     * @param settings up to 64 settings, each with its own key
     * @return the values of those settings
     * @throws IllegalArgumentException when there are more than 64 settings
     *     or two share a key
     */
    Settings settings(List<Setting<?>> settings);

    /**
     * Services addons share with each other on this server.
     *
     * @return the services of this server, the same for every addon
     */
    Services services();

    /**
     * An object of the platform this server runs, such as the Atlas plugin
     * itself or the proxy server.
     *
     * @param type the platform type, such as {@code JavaPlugin} on Paper or
     *     {@code ProxyServer} on Velocity
     * @param <T> the platform type
     * @return the object of that type
     * @throws IllegalArgumentException when this platform has no object of
     *     that type
     */
    <T> T platform(Class<T> type);

    /**
     * Messages to and from the addon's Lua half on the panel.
     *
     * @return the messages of this addon
     */
    Game game();

    /**
     * A folder that belongs to this addon and survives restarts of the
     * server.
     *
     * @return the folder, created on first use
     */
    Path folder();
}
