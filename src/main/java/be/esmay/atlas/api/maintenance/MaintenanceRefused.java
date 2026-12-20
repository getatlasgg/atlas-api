package be.esmay.atlas.api.maintenance;

import java.util.Objects;

/**
 * The panel took the switch but could not follow it.
 */
public final class MaintenanceRefused extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final Reason reason;

    /**
     * Describes why the switch did not change.
     *
     * @param scope what the switch covers
     * @param reason why the panel refused
     */
    public MaintenanceRefused(MaintenanceScope scope, Reason reason) {
        super("maintenance of " + scope + " did not change: " + Objects.requireNonNull(reason, "reason").name().toLowerCase().replace('_', ' '));
        this.reason = reason;
    }

    /**
     * Why the panel refused.
     *
     * @return the reason
     */
    public Reason reason() {
        return this.reason;
    }

    /**
     * Why a switch did not change.
     */
    public enum Reason {

        /**
         * No group on the network has that name.
         */
        NO_GROUP,

        /**
         * No running server on the network has that name.
         */
        NO_SERVER,

        /**
         * The worker did not pass the switch on, such as a window that
         * already ended.
         */
        NOT_PASSED
    }
}
