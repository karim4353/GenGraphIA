package com.gengraphia.generator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AiEnricherTest {
    @Test
    public void testFallback() {
        AiEnricher e = new AiEnricher(42L);
        String out = e.enrich("Device");
        assertNotNull(out);
        assertFalse(out.isEmpty());
    }
}
