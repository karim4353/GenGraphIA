package com.gengraphia.generator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProceduralGeneratorTest {
    @Test
    public void testDeterministic() {
        ComplexityController c1 = new ComplexityController(123L, 20, 3, 2.0, 0.0);
        ProceduralGenerator p1 = new ProceduralGenerator(c1);
        var g1 = p1.generate();
        ComplexityController c2 = new ComplexityController(123L, 20, 3, 2.0, 0.0);
        ProceduralGenerator p2 = new ProceduralGenerator(c2);
        var g2 = p2.generate();
        assertEquals(g1.traversal().V().count().next(), g2.traversal().V().count().next());
    }
}
