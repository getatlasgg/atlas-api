package be.esmay.atlas.api.addon.menu;

import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Menus a player opens in game. Java 1.21.6 and newer get a dialog; older Java clients and Bedrock get a chest.
 */
public interface Menus {

    /**
     * Opens a menu for a player. On a proxy, the Atlas plugin on the player's server draws it. A dialog answers once,
     * on Save, with every switch the player changed. A chest answers on each click with the one switch it turned.
     *
     * @param player the player
     * @param menu what the menu holds
     * @param changed gets the keys of the switches the player turned and their new state, on the thread that heard
     *     them
     * @return whether the menu opened; false when the player is offline or their server can't draw one, such as a
     *     server without the Atlas plugin
     */
    boolean open(UUID player, Menu menu, Consumer<Map<String, Boolean>> changed);
}
