package be.esmay.atlas.api.settings.page;

import be.esmay.atlas.api.settings.Setting.Level;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Makes a class a page of plugin settings. The panel shows the page as its
 * own item in the sidebar of each group or server it is on, and as a heading
 * on the network's Plugins page. Its {@link Setting} fields are the settings
 * on the page.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Page {

    /**
     * The page's name in English, 1 to 200 characters.
     *
     * @return the name
     */
    String name();

    /**
     * The page's name in Dutch, 1 to 200 characters.
     *
     * @return the name
     */
    String dutch();

    /**
     * The icon of the sidebar item, such as {@code package}, {@code flag} or
     * {@code grid}.
     *
     * @return the icon's name
     */
    String icon() default "puzzle";

    /**
     * Where the page has a sidebar item. The network always shows it, so
     * {@link Level#NETWORK} adds nothing.
     *
     * @return the places
     */
    Level[] on() default {Level.GROUP, Level.SERVER};
}
