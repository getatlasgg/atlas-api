package be.esmay.atlas.api.settings.page;

import be.esmay.atlas.api.event.Subscription;

/**
 * A page Atlas keeps filled. When someone saves a change in the panel, Atlas
 * sets the plain fields that changed, puts the entries that changed into
 * maps and lists and removes the deleted ones, without ever clearing a map
 * or list. Then the listeners run.
 */
public interface PageSettings {

    /**
     * Listens for saved changes. The listener runs after the fields hold the
     * new values: on the main thread on Paper and Minestom, and on Atlas's own
     * thread on proxies, so it hands slow work to the platform's scheduler.
     *
     * @param listener what runs after each change
     * @return the subscription, which ends when it is closed
     */
    Subscription onChange(Runnable listener);
}
