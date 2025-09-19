package com.gengraphia.generator;

import java.util.Random;

/**
 * Deterministic template-based enricher for labels/metadata.
 */
public class TemplateEnricher {
    private final Random rnd;

    public TemplateEnricher(long seed){
        this.rnd = new Random(seed);
    }

    public String enrichLabel(String baseType){
        // Generates realistic-sounding labels deterministically
        String[] adj = new String[] { "Advanced","Prime","Global","NextGen","Secure","Smart" };
        String[] noun = new String[] { "Sensor","Node","Supplier","Assembly","Unit","Connector" };
        return adj[(int)(Math.abs(rnd.nextLong())%adj.length)] + " " + baseType + " " + noun[(int)(Math.abs(rnd.nextLong())%noun.length)];
    }
}
