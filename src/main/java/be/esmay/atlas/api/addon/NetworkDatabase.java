package be.esmay.atlas.api.addon;

import java.util.Objects;

/**
 * How a game part reaches a network database the addon declares under {@code [[databases]]}. The database lives on
 * the nodes, so it answers while the panel is away.
 *
 * @param uri the whole address with the login, such as {@code postgres://...} or {@code redis://...}
 * @param host the host
 * @param port the port
 * @param name the database name
 * @param username the login's name
 * @param password the login's password
 */
public record NetworkDatabase(String uri, String host, int port, String name, String username, String password) {

    /**
     * Checks that every part is there.
     */
    public NetworkDatabase {
        Objects.requireNonNull(uri, "uri");
        Objects.requireNonNull(host, "host");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(username, "username");
        Objects.requireNonNull(password, "password");

        if (port < 1 || port > 65535) {
            throw new IllegalArgumentException("a port runs from 1 to 65535");
        }
    }

    @Override
    public String toString() {
        return "NetworkDatabase[" + this.username + "@" + this.host + ":" + this.port + "/" + this.name + "]";
    }
}
