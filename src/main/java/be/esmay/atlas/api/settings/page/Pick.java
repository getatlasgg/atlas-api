package be.esmay.atlas.api.settings.page;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Makes a {@code String} setting a dropdown of the keys in a map of entries
 * on a {@link Page} of the same plugin, such as the items people add on an
 * Items page. The value stays the key, so the field reads as any other
 * text. Renaming an entry on that page carries the new key into the fields
 * that picked it. A panel older than Atlas 0.3.0 shows a text field.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Pick {

    /**
     * The page class that holds the map, marked with {@link Page}.
     *
     * @return the page class
     */
    Class<?> page();

    /**
     * The Java name of the map field on that page, a {@link Setting} field
     * of type {@code Map<String, ...>}.
     *
     * @return the field's name
     */
    String list();

    /**
     * Whether the dropdown also lists every item of the game, under its own
     * heading below the entries.
     *
     * @return whether game items are options too
     */
    boolean minecraft() default false;
}
