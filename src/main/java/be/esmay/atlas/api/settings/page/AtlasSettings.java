package be.esmay.atlas.api.settings.page;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a class whose fields are settings: a section of a page, or an entry
 * of a map or list. Atlas creates it with its constructor without
 * parameters, so its field initialisers are the defaults a new entry starts
 * with. A sealed interface whose classes each carry this mark lets people
 * pick one of those classes for an entry.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface AtlasSettings {
}
