package be.esmay.atlas.api.settings.page;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * The lowest and highest value of a number, or of a {@link java.time.Duration}
 * in seconds. The panel shows the range beside the field.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Range {

    /**
     * The lowest value.
     *
     * @return the lowest value, or the type's lowest when left out
     */
    double min() default Double.NEGATIVE_INFINITY;

    /**
     * The highest value.
     *
     * @return the highest value, or the type's highest when left out
     */
    double max() default Double.POSITIVE_INFINITY;
}
