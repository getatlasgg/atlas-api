package be.esmay.atlas.api.addon;

import java.util.Optional;

/**
 * Services that addons and plugins share on one server, found by the
 * interface they implement.
 */
public interface Services {

    /**
     * Offers a service under an interface. Publishing the same interface again
     * replaces the earlier service.
     *
     * @param type the interface others find the service by
     * @param service the service
     * @param <T> the interface
     * @throws IllegalArgumentException when the service does not implement
     *     the type
     */
    <T> void publish(Class<T> type, T service);

    /**
     * The service published under an interface.
     *
     * @param type the interface
     * @param <T> the interface
     * @return the service, or empty while nothing publishes it
     */
    <T> Optional<T> find(Class<T> type);
}
