package be.esmay.atlas.api.server;

import be.esmay.atlas.api.drain.DrainListener;
import be.esmay.atlas.api.drain.Draining;
import be.esmay.atlas.api.drain.PlayerHold;
import be.esmay.atlas.api.drain.ProxyMoveListener;
import be.esmay.atlas.api.event.Subscription;
import be.esmay.atlas.api.scaling.ScaleRefused;
import be.esmay.atlas.api.scaling.ScaledGroup;
import be.esmay.atlas.api.scaling.ScalingHold;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * This server, as Atlas knows it.
 */
public interface LocalServer {

    /**
     * This server's id. The worker sends it when it connects, so it is empty
     * until then.
     *
     * @return the id, or empty before the worker first connected
     */
    Optional<String> id();

    /**
     * Whether the Atlas worker on this node is connected right now.
     *
     * @return true while the worker is connected
     */
    boolean connected();

    /**
     * The metadata this server publishes to the network.
     *
     * @return this server's metadata
     */
    ServerMetadata metadata();

    /**
     * Whether Atlas is replacing this server right now.
     *
     * @return the replacement and its deadline, or empty while this server takes players
     */
    Optional<Draining> draining();

    /**
     * Listens for Atlas starting or stopping to replace this server. A
     * listener added while this server already drains hears that start at once.
     *
     * @param listener hears each start and stop
     * @return the subscription, which ends when it is closed
     */
    Subscription onDraining(DrainListener listener);

    /**
     * Keeps the players on this server while Atlas replaces it, such as
     * while a region server saves and hands its lease to the replacement.
     * A hold taken while this server is not draining also counts once it is.
     *
     * @return the hold, which lets the players go when released
     */
    PlayerHold holdPlayers();

    /**
     * Listens for players of this server moving to another proxy while a
     * rollout replaces the proxy they came through.
     *
     * @param listener hears each move, each player that comes back, and the end
     * @return the subscription, which ends when it is closed
     */
    Subscription onProxyMoves(ProxyMoveListener listener);

    /**
     * Keeps the players of this server on their proxy while a rollout replaces
     * it, such as until the current round ends. The proxy moves them once
     * every hold is released, or at the move's deadline.
     *
     * @return the hold, which lets the players go when released
     */
    PlayerHold holdProxyMoves();

    /**
     * Keeps this server open while it holds something players still need,
     * such as an open replay. Each hold's reason shows on the server in the
     * panel.
     *
     * @param reason what the panel shows, up to {@link ScaledGroup#LONGEST_REASON} characters
     * @return the hold, which lets Atlas close this server again when released
     * @throws IllegalArgumentException when the reason is blank, too long or more than one line
     */
    ScalingHold keepOpen(String reason);

    /**
     * Asks Atlas to close this server, such as once its replay finished. The
     * group's scaling must be set to Your code. This server takes no new
     * players from then on and stops once its players left and nothing keeps
     * it open. At the group's fewest servers Atlas starts a replacement.
     *
     * @param reason what the activity feed shows beside the ask, up to
     *     {@link ScaledGroup#LONGEST_REASON} characters
     * @return the group's server count once the panel took the ask; fails
     *     with {@link ScaleRefused} when this server cannot be closed by code
     *     and with {@link be.esmay.atlas.api.lock.PanelUnreachable} while the
     *     panel cannot be reached
     * @throws IllegalArgumentException when the reason is too long
     */
    CompletableFuture<Integer> close(String reason);

    /**
     * Where this server is in its game loop, read from its metadata.
     *
     * @return the phase, {@link GamePhase#WAITING} until one is set
     */
    default GamePhase phase() {
        return GamePhase.of(this.metadata().all().get(ServerMetadata.PHASE));
    }

    /**
     * Sets where this server is in its game loop.
     *
     * @param phase the new phase
     */
    default void phase(GamePhase phase) {
        this.metadata().set(ServerMetadata.PHASE, phase.key());
    }
}
