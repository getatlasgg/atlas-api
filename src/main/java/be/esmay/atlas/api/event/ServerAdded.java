package be.esmay.atlas.api.event;

import be.esmay.atlas.api.server.AtlasServer;
import java.util.Objects;

/**
 * A server joined the view. It fires once the server runs and its port
 * answers, before its plugin reported, so the server may not take players
 * yet.
 *
 * @param server the new server
 */
public record ServerAdded(AtlasServer server) implements ServerEvent {

    public ServerAdded {
        Objects.requireNonNull(server, "server");
    }
}
