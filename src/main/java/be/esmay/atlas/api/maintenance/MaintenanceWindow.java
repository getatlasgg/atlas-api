package be.esmay.atlas.api.maintenance;

import java.time.Instant;
import java.util.Objects;
import java.util.Optional;

/**
 * One maintenance switch: players stay out from {@code startsAt}, or at once
 * without it, until {@code endsAt}, or until someone opens it without it.
 *
 * @param message what players read while it is closed, at most 256
 *     characters
 * @param startsAt when it closes, empty to close at once
 * @param endsAt when it opens by itself, empty to stay closed until
 *     someone opens it
 * @param warnMinutes for the network, the minutes online players are
 *     warned before they are disconnected, 0 to 60
 */
public record MaintenanceWindow(String message, Optional<Instant> startsAt, Optional<Instant> endsAt, int warnMinutes) {

    /**
     * The longest message the panel keeps.
     */
    public static final int LONGEST_MESSAGE = 256;

    /**
     * The most minutes of warning before players are disconnected.
     */
    public static final int MOST_WARN_MINUTES = 60;

    /**
     * Checks the window.
     *
     * @throws IllegalArgumentException when the message is too long, the
     *     warning is out of range, or it ends before it starts
     */
    public MaintenanceWindow {
        Objects.requireNonNull(message, "message");
        Objects.requireNonNull(startsAt, "startsAt");
        Objects.requireNonNull(endsAt, "endsAt");

        if (message.length() > MaintenanceWindow.LONGEST_MESSAGE) {
            throw new IllegalArgumentException("a maintenance message holds at most " + MaintenanceWindow.LONGEST_MESSAGE + " characters");
        }

        if (warnMinutes < 0 || warnMinutes > MaintenanceWindow.MOST_WARN_MINUTES) {
            throw new IllegalArgumentException("a maintenance warning is 0 to " + MaintenanceWindow.MOST_WARN_MINUTES + " minutes");
        }

        if (startsAt.isPresent() && endsAt.isPresent() && !endsAt.get().isAfter(startsAt.get())) {
            throw new IllegalArgumentException("a maintenance window ends after it starts");
        }
    }

    /**
     * A window that closes at once and stays closed until someone opens it.
     *
     * @param message what players read while it is closed
     * @return the window
     */
    public static MaintenanceWindow closed(String message) {
        return new MaintenanceWindow(message, Optional.empty(), Optional.empty(), 0);
    }

    /**
     * Whether players are kept out at a moment.
     *
     * @param now the moment to check
     * @return true between the start and the end
     */
    public boolean closedAt(Instant now) {
        return this.startsAt.map(starts -> !now.isBefore(starts)).orElse(true) && this.endsAt.map(now::isBefore).orElse(true);
    }
}
