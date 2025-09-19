package com.gengraphia.generator;

import org.apache.tinkerpop.gremlin.structure.Graph;
import org.apache.tinkerpop.gremlin.tinkergraph.structure.TinkerGraph;

/**
 * Orchestrator that composes procedural generation, AI enrichment and time evolution.
 */
public class GraphGenerator {
    private final ComplexityController complexity;
    private final ProceduralGenerator procedural;
    private final AiEnricher ai;
    private final TimeEvolver evolver;

    public GraphGenerator(ComplexityController complexity){
        this.complexity = complexity;
        this.procedural = new ProceduralGenerator(complexity);
        this.ai = new AiEnricher(complexity.getSeed());
        this.evolver = new TimeEvolver(complexity.getSeed()+1);
    }

    public TinkerGraph generate(){
        TinkerGraph g = procedural.generate();
        // apply simple enrichment using AiEnricher on node properties
        g.traversal().V().forEachRemaining(v -> {
            String type = v.property("type").orElse("Entity").toString();
            String label = ai.enrich(type);
            v.property("label", label);
        });
        // simulate a small evolution
        evolver.applyEvents(g, Math.max(1, complexity.getDepth()));
        return g;
    }
}
