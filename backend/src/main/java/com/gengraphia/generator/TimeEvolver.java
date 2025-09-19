package com.gengraphia.generator;

import org.apache.tinkerpop.gremlin.structure.Graph;
import org.apache.tinkerpop.gremlin.structure.Vertex;

import java.util.Random;
import java.util.List;
import java.util.ArrayList;

/**
 * Simulates time-evolution by applying simple events over graph.
 */
public class TimeEvolver {
    private final Random rnd;
    public TimeEvolver(long seed){
        this.rnd = new Random(seed);
    }

    public void applyEvents(Graph g, int steps){
        List<Vertex> vs = new ArrayList<>();
        g.traversal().V().toList().forEach(v -> vs.add((Vertex)v));
        for(int s=0;s<steps;s++){
            if(vs.isEmpty()) break;
            if(rnd.nextDouble() < 0.3){
                // add new vertex
                Vertex v = g.addVertex("label","Entity","id","t_new_"+s);
                vs.add(v);
            } else {
                // remove a vertex occasionally (simulate churn)
                if(rnd.nextDouble() < 0.1 && vs.size()>1){
                    Vertex rem = vs.remove(rnd.nextInt(vs.size()));
                    rem.remove();
                }
            }
        }
    }
}
