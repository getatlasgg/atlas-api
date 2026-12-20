package be.esmay.atlas.api.maintenance;

import java.util.Objects;
import java.util.Optional;

/**
 * A switch that changed, or a window that started or ended.
 *
 * @param scope what the switch covers
 * @param window the switch now, empty once it is open
 * @param closed whether players are kept out now
 */
public record MaintenanceChange(MaintenanceScope scope, Optional<MaintenanceWindow> window, boolean closed) {

    /**
     * Checks the change.
     */
    public MaintenanceChange {
        Objects.requireNonNull(scope, "scope");
        Objects.requireNonNull(window, "window");
    }
}
