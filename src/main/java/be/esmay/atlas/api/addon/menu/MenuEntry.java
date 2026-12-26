package be.esmay.atlas.api.addon.menu;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * One line of a menu.
 */
public sealed interface MenuEntry {

    /**
     * The entry's name, in MiniMessage.
     *
     * @return the name
     */
    String name();

    /**
     * A switch the player turns on or off. A chest shows the look of its current state.
     *
     * @param key the key the change comes back under, letters, digits, dots, dashes and underscores
     * @param name the name, in MiniMessage
     * @param on whether it is on when the menu opens
     * @param whenOn the item and lore while it is on
     * @param whenOff the item and lore while it is off
     */
    record Switch(String key, String name, boolean on, MenuLook whenOn, MenuLook whenOff) implements MenuEntry {

        private static final Pattern KEY = Pattern.compile("[A-Za-z0-9_.-]{1,64}");

        /**
         * Checks the switch.
         *
         * @throws IllegalArgumentException when the key is not 1 to 64 letters, digits, dots, dashes or underscores
         */
        public Switch {
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(whenOn, "whenOn");
            Objects.requireNonNull(whenOff, "whenOff");

            if (key == null || !Switch.KEY.matcher(key).matches()) {
                throw new IllegalArgumentException("a switch key is 1 to 64 letters, digits, dots, dashes or underscores");
            }
        }
    }

    /**
     * A line the player sees and can't change. A chest shows the item with every lore
     * line, a dialog shows the name followed by the first lore line.
     *
     * @param name the name, in MiniMessage
     * @param look the item and lore
     */
    record Locked(String name, MenuLook look) implements MenuEntry {

        /**
         * Checks the line.
         */
        public Locked {
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(look, "look");
        }
    }
}
