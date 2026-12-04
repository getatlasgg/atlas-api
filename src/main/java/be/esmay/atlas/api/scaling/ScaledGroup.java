package be.esmay.atlas.api.scaling;

import be.esmay.atlas.api.server.AtlasServer;
import java.util.concurrent.CompletableFuture;

/**
 * A Scaled group whose servers this server's code decides. The group's
 * scaling must be set to Your code in the panel.
 */
public interface ScaledGroup {

    /**
     * The most servers one ask names.
     */
    int MOST_SERVERS = 1000;

    /**
     * The longest reason in characters.
     */
    int LONGEST_REASON = 200;

    /**
     * The name this group was asked for.
     *
     * @return the group's name, matched without case or spacing
     */
    String name();

    /**
     * Asks Atlas to keep {@code servers} servers in this group. Atlas keeps
     * the count within the group's fewest and most servers, the plan and the
     * room on the nodes, and never touches servers a person started.
     *
     * @param servers from zero up to {@link #MOST_SERVERS}
     * @param reason what the activity feed shows beside the ask, up to
     *     {@link #LONGEST_REASON} characters
     * @return the count Atlas keeps once the panel took the ask; fails with
     *     {@link ScaleRefused} when the group cannot follow it or, with reason
     *     {@link ScaleRefused.Reason#NOT_PASSED}, when the node does not pass
     *     the ask on, and with
     *     {@link be.esmay.atlas.api.lock.PanelUnreachable} while the panel
     *     cannot be reached
     * @throws IllegalArgumentException when servers or the reason is out of
     *     range
     */
    CompletableFuture<Integer> scaleTo(int servers, String reason);

    /**
     * Asks Atlas for one more server in this group, such as a replay server
     * for a player. Two asks at once get two servers.
     *
     * @param reason what the activity feed shows beside the ask, up to
     *     {@link #LONGEST_REASON} characters
     * @return the new server once a transfer to it will land; fails with
     *     {@link ScaleRefused} when the group cannot start it, with reason
     *     {@link ScaleRefused.Reason#START_FAILED} when it does not take
     *     players within five minutes, with reason
     *     {@link ScaleRefused.Reason#NOT_PASSED} when the node does not pass
     *     the ask on, and with
     *     {@link be.esmay.atlas.api.lock.PanelUnreachable} while the panel
     *     cannot be reached
     * @throws IllegalArgumentException when the reason is too long
     */
    CompletableFuture<AtlasServer> startOne(String reason);
}
