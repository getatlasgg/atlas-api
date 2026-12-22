package be.esmay.atlas.api;

import be.esmay.atlas.api.addon.Services;
import be.esmay.atlas.api.compass.Compass;
import be.esmay.atlas.api.event.Events;
import be.esmay.atlas.api.lock.Locks;
import be.esmay.atlas.api.maintenance.Maintenance;
import be.esmay.atlas.api.scaling.ScaledGroup;
import be.esmay.atlas.api.scaling.Signals;
import be.esmay.atlas.api.server.LocalServer;
import be.esmay.atlas.api.server.ServerDirectory;
import be.esmay.atlas.api.server.Setup;
import be.esmay.atlas.api.settings.Setting;
import be.esmay.atlas.api.settings.Settings;
import be.esmay.atlas.api.settings.page.Page;
import be.esmay.atlas.api.settings.page.PageSettings;
import be.esmay.atlas.api.transfer.Transfers;
import java.util.List;
import java.util.Optional;

/**
 * Atlas as a plugin on this server sees it. The Atlas plugin provides one
 * instance: on Paper through the services manager, on Velocity and
 * BungeeCord through the Atlas plugin's own instance.
 */
public interface Atlas {

    /**
     * The running servers of the whole network.
     *
     * @return the live view of those servers
     */
    ServerDirectory servers();

    /**
     * This server.
     *
     * @return this server as Atlas knows it
     */
    LocalServer self();

    /**
     * Where to listen for changes to the servers in {@link #servers()}.
     *
     * @return the events of this Atlas instance
     */
    Events events();

    /**
     * The map setup this server runs, when it is a setup server.
     *
     * @return the setup, or empty on every other server
     */
    Optional<Setup> setup();

    /**
     * Network-wide leases with fencing tokens.
     *
     * @return the leases of this server
     */
    Locks locks();

    /**
     * Player transfers between servers, built on the leases of
     * {@link #locks()}.
     *
     * @return the transfers of this server
     */
    Transfers transfers();

    /**
     * Where players go when they join, leave a server, or are sent into a
     * group.
     *
     * @return the compass of this server
     */
    Compass compass();

    /**
     * A Scaled group whose servers this server's code decides.
     *
     * @param name the group's name, matched without case or spacing
     * @return the group, checked by the panel on each ask
     * @throws IllegalArgumentException when the name is blank or longer
     *     than 100 characters
     */
    ScaledGroup group(String name);

    /**
     * The network's signals, which scaling rules read.
     *
     * @return the signals of this network
     */
    Signals signals();

    /**
     * Declares a plugin's settings, which the panel shows on the Plugins pages
     * of the network, each group and each server that runs this plugin.
     * Declaring the same plugin again replaces its settings.
     *
     * @param plugin the plugin's name as the panel shows it, 1 to 64
     *     letters, digits, spaces, dots, dashes or underscores
     * @param version the plugin's version, at most 64 characters
     * @param settings up to 64 settings, each with its own key
     * @return the values of those settings
     * @throws IllegalArgumentException when the name or version breaks its
     *     rule, there are more than 64 settings, or two share a key
     */
    Settings settings(String plugin, String version, List<Setting<?>> settings);

    /**
     * Declares one page of a plugin's settings from a {@link Page} class, and
     * fills its {@link be.esmay.atlas.api.settings.page.Setting} fields with
     * the values the panel holds for this server. Each call adds a page to the
     * plugin; calling again with the same page replaces it.
     *
     * @param plugin the plugin's name as the panel shows it, 1 to 64
     *     letters, digits, spaces, dots, dashes or underscores
     * @param version the plugin's version, at most 64 characters
     * @param page an instance of a class marked {@link Page}; its
     *     {@link be.esmay.atlas.api.settings.page.Setting} maps and lists of
     *     entries are mutable and stay the same objects, while other fields
     *     get new values
     * @return the page, which tells when values change
     * @throws IllegalArgumentException when the name or version breaks its
     *     rule, the class has no {@link Page} mark, a field has a type Atlas
     *     cannot show, or the settings of every plugin no longer fit in one
     *     settings frame
     */
    PageSettings settings(String plugin, String version, Object page);

    /**
     * The maintenance switches of the network, its groups and its servers.
     *
     * @return the switches as this server holds them
     */
    Maintenance maintenance();

    /**
     * Services that addons and plugins share on this server.
     *
     * @return the services of this server
     */
    Services services();
}
