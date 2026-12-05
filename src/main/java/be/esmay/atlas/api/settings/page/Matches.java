package be.esmay.atlas.api.settings.page;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * A regular expression a whole text value, or each item of a list of texts,
 * matches. The panel refuses other values and shows the rule.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Matches {

    /**
     * The expression, which the panel and the plugin both check, so it keeps
     * to syntax Java and Go share.
     *
     * @return the expression
     */
    String value();

    /**
     * The rule as people read it in English, such as "Use #RRGGBB".
     *
     * @return the rule
     */
    String english();

    /**
     * The rule as people read it in Dutch.
     *
     * @return the rule
     */
    String dutch();
}
