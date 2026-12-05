package be.esmay.atlas.api.settings.page;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Puts a field of a {@link Page} class on the page. Fields without it stay
 * private to the plugin. Inside an {@link AtlasSettings} class every field
 * is a setting, so it needs no mark there.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Setting {
}
