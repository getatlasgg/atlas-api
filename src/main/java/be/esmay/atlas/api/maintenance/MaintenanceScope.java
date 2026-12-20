package be.esmay.atlas.api.maintenance;

import java.util.Objects;

/**
 * What a maintenance switch keeps players out of.
 */
public sealed interface MaintenanceScope {

    /**
     * The whole network.
     *
     * @return the network scope
     */
    static MaintenanceScope network() {
        return new Network();
    }

    /**
     * One group.
     *
     * @param name the group's name
     * @return the group scope
     */
    static MaintenanceScope group(String name) {
        return new Group(name);
    }

    /**
     * One server.
     *
     * @param name the server's name
     * @return the server scope
     */
    static MaintenanceScope server(String name) {
        return new Server(name);
    }

    /**
     * The whole network.
     */
    record Network() implements MaintenanceScope {
    }

    /**
     * One group, by name.
     *
     * @param name the group's name
     */
    record Group(String name) implements MaintenanceScope {

        /**
         * Checks the name.
         */
        public Group {
            Objects.requireNonNull(name, "name");
        }
    }

    /**
     * One server, by name.
     *
     * @param name the server's name
     */
    record Server(String name) implements MaintenanceScope {

        /**
         * Checks the name.
         */
        public Server {
            Objects.requireNonNull(name, "name");
        }
    }
}
