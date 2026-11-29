package be.esmay.atlas.api.addon;

/**
 * An addon that the Atlas plugin loads from the panel's Addons page. The
 * class named by {@code main} in {@code addon.toml} implements this interface
 * and has a public constructor without parameters.
 */
public interface AtlasAddon {

    /**
     * Starts the addon after the addons it depends on.
     *
     * @param context what this addon reaches on this server
     */
    void enable(AddonContext context);

    /**
     * Stops the addon before the addons it depends on, when the server stops.
     */
    default void disable() {
    }
}
