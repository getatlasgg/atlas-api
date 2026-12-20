package be.esmay.atlas.api.maintenance;

import be.esmay.atlas.api.event.Subscription;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

/**
 * The maintenance switches of the network, its groups and its servers. Every
 * server holds them, so reading them works while the panel is away; changing
 * them goes through the panel, which writes a line naming the plugin to the
 * activity feed.
 */
public interface Maintenance {

    /**
     * The switch the panel holds for a scope.
     *
     * @param scope the network, a group or a server
     * @return the window, or empty when the scope is open
     */
    Optional<MaintenanceWindow> window(MaintenanceScope scope);

    /**
     * Whether players are kept out of a scope now. A group is closed when the
     * network is, and a server when its group or the network is.
     *
     * @param scope the network, a group or a server
     * @return true while it is closed
     */
    boolean closed(MaintenanceScope scope);

    /**
     * Listens for switches that change, and for windows that start or end.
     *
     * @param listener called on the Atlas thread with each change
     * @return closing it stops the calls
     */
    Subscription listen(Consumer<MaintenanceChange> listener);

    /**
     * Closes a scope.
     *
     * @param plugin the plugin's name for the activity feed, 1 to 64
     *     letters, digits, spaces, dots, dashes or underscores
     * @param scope the network, a group or a server
     * @param window when and how long
     * @return completes once the panel saved it, or fails with
     *     {@link MaintenanceRefused} or
     *     {@link be.esmay.atlas.api.lock.PanelUnreachable}
     * @throws IllegalArgumentException when the plugin name breaks its rule
     */
    CompletableFuture<Void> close(String plugin, MaintenanceScope scope, MaintenanceWindow window);

    /**
     * Opens a scope.
     *
     * @param plugin the plugin's name for the activity feed
     * @param scope the network, a group or a server
     * @return completes once the panel saved it, or fails like
     *     {@link #close(String, MaintenanceScope, MaintenanceWindow)}
     * @throws IllegalArgumentException when the plugin name breaks its rule
     */
    CompletableFuture<Void> open(String plugin, MaintenanceScope scope);
}
