package be.esmay.atlas.api.settings.page;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * The name the panel shows for a setting, an entry type or an enum constant.
 * Without it the panel shows the Java name in words, so
 * {@code itemsPerPlayer} reads "Items per player".
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.TYPE})
public @interface Label {

    /**
     * The name in English, 1 to 200 characters.
     *
     * @return the name
     */
    String name();

    /**
     * The name in Dutch, 1 to 200 characters.
     *
     * @return the name
     */
    String dutch();
}
