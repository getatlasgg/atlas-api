package be.esmay.atlas.api.settings.page;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Puts a {@link Page} under its own heading in the sidebar of each group or
 * server it is on. Pages with the same English category name share one
 * heading, also across plugins. A panel older than Atlas 0.3.0 shows the page
 * without a heading.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Category {

    /**
     * The heading in English, 1 to 40 characters.
     *
     * @return the heading
     */
    String name();

    /**
     * The heading in Dutch, 1 to 40 characters.
     *
     * @return the heading
     */
    String dutch();
}
