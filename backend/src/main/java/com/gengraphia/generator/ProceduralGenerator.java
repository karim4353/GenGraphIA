package com.gengraphia.generator;

import java.util.*;
import org.apache.tinkerpop.gremlin.structure.Vertex;
import org.apache.tinkerpop.gremlin.tinkergraph.structure.TinkerGraph;

/**
 * Simple rule-based procedural graph generator.
 * Deterministic given a seed.
 */
public class ProceduralGenerator {
    private final Random rnd;
    private final ComplexityController complexity;

    public ProceduralGenerator(ComplexityController complexity){
        this.complexity = complexity;
        this.rnd = new Random(complexity.getSeed());
    }

    public TinkerGraph generate(){
        TinkerGraph graph = TinkerGraph.open();
        int target = complexity.getNodeCount();
        List<Vertex> nodes = new ArrayList<>();
        for(int i=0;i<target;i++){
            Vertex v = graph.addVertex("label","Entity","id","n"+i);
            v.property("type", "EntityType"+(i%5));
            nodes.add(v);
            if(i>0){
                // connect to previous with some branching
                int parent = rnd.nextInt(i);
                nodes.get(parent).addEdge("relatedTo", v);
                // occasional extra edges for branching
                if(rnd.nextDouble() < 0.3){
                    int other = rnd.nextInt(i);
                    nodes.get(other).addEdge("relatedTo", v);
                }
            }
        }
        return graph;
    }
}
