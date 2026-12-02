package be.esmay.atlas.api.scaling;

/**
 * Keeps this server open: Atlas never picks it to close or drain while a hold
 * is taken, though a rolling update still replaces it. The panel lists each
 * hold's reason on the server, newest first. An older panel ignores the
 * hold.
 */
public interface ScalingHold extends AutoCloseable {

    /**
     * The reason the panel shows.
     *
     * @return the reason
     */
    String reason();

    /**
     * Changes the reason in place, such as when another replay opens.
     *
     * @param reason up to {@link ScaledGroup#LONGEST_REASON} characters
     * @throws IllegalArgumentException when the reason is blank, too long or more than one line
     */
    void reason(String reason);

    /**
     * Lets Atlas close this server again once no other hold keeps it open.
     * Releasing twice does nothing.
     */
    void release();

    /**
     * Same as {@link #release()}.
     */
    @Override
    default void close() {
        this.release();
    }
}
