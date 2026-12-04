package be.esmay.atlas.api.player;

import java.util.UUID;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PlatformTest {

    @Test
    void aFloodgateUuidIsBedrock() {
        Assertions.assertEquals(Platform.BEDROCK, Platform.of(UUID.fromString("00000000-0000-0000-0009-01f2c3d4e5f6")));
    }

    @Test
    void aMojangUuidIsJava() {
        Assertions.assertEquals(Platform.JAVA, Platform.of(UUID.fromString("069a79f4-44e9-4726-a5be-fca90e38aaf5")));
    }
}
