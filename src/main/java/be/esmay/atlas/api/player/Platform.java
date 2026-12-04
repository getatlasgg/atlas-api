package be.esmay.atlas.api.player;

import java.util.UUID;

/**
 * The edition a player joined from. Floodgate gives every Bedrock player a
 * UUID whose upper 64 bits are zero, so the UUID alone tells the two apart on
 * any server behind the proxy.
 */
public enum Platform {
    JAVA,
    BEDROCK;

    /**
     * Reads the platform from a player's UUID.
     *
     * @param id the player's UUID
     * @return {@link #BEDROCK} for a Floodgate UUID, otherwise {@link #JAVA}
     */
    public static Platform of(UUID id) {
        return id.getMostSignificantBits() == 0 ? Platform.BEDROCK : Platform.JAVA;
    }
}
