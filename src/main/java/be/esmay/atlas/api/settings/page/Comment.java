package be.esmay.atlas.api.settings.page;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * A line the panel shows under a setting's name.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Comment {

    /**
     * The line in English, 1 to 200 characters.
     *
     * @return the line
     */
    String value();

    /**
     * The line in Dutch, 1 to 200 characters.
     *
     * @return the line
     */
    String dutch();
}
