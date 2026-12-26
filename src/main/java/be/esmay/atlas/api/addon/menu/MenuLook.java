package be.esmay.atlas.api.addon.menu;

import java.util.List;
import java.util.regex.Pattern;

/**
 * How an entry looks in a chest.
 *
 * @param item a Minecraft item key, such as {@code minecraft:lime_dye}
 * @param lore the lines under the name, in MiniMessage
 */
public record MenuLook(String item, List<String> lore) {

    private static final Pattern ITEM = Pattern.compile("([a-z0-9_.-]+:)?[a-z0-9_./-]+");

    /**
     * Checks the look.
     *
     * @throws IllegalArgumentException when the item is not a Minecraft key
     */
    public MenuLook {
        if (item == null || !MenuLook.ITEM.matcher(item).matches()) {
            throw new IllegalArgumentException("an item is a Minecraft key, such as minecraft:lime_dye");
        }

        lore = List.copyOf(lore);
    }
}
