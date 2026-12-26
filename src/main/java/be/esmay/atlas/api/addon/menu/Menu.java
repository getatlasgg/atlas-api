package be.esmay.atlas.api.addon.menu;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * A menu: a title over its entries, in the order given.
 *
 * @param title the title, in MiniMessage
 * @param entries up to 27 entries, each switch with its own key
 */
public record Menu(String title, List<MenuEntry> entries) {

    /**
     * The most entries a menu holds, one chest of three rows.
     */
    public static final int MOST_ENTRIES = 27;

    /**
     * Checks the menu.
     *
     * @throws IllegalArgumentException when there are more than 27 entries or two switches share a key
     */
    public Menu {
        Objects.requireNonNull(title, "title");
        entries = List.copyOf(entries);

        if (entries.size() > Menu.MOST_ENTRIES) {
            throw new IllegalArgumentException("a menu holds at most " + Menu.MOST_ENTRIES + " entries");
        }

        Set<String> keys = new HashSet<>();

        for (MenuEntry entry : entries) {
            if (entry instanceof MenuEntry.Switch toggle && !keys.add(toggle.key())) {
                throw new IllegalArgumentException("two switches share the key " + toggle.key());
            }
        }
    }
}
