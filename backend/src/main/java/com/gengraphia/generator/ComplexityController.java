package com.gengraphia.generator;

import java.util.Map;

public class ComplexityController {
    private final long seed;
    private final int nodeCount;
    private final int depth;
    private final double branchingFactor;
    private final double cycleProbability;

    public ComplexityController(long seed, int nodeCount, int depth, double branchingFactor, double cycleProbability){
        this.seed = seed;
        this.nodeCount = nodeCount;
        this.depth = depth;
        this.branchingFactor = branchingFactor;
        this.cycleProbability = cycleProbability;
    }

    public static ComplexityController fromMap(Map<String,Object> m){
        long seed = ((Number)m.getOrDefault("seed", 42)).longValue();
        int nodeCount = ((Number)m.getOrDefault("nodeCount", 50)).intValue();
        int depth = ((Number)m.getOrDefault("depth", 4)).intValue();
        double branching = ((Number)m.getOrDefault("branchingFactor", 2.0)).doubleValue();
        double cycleProb = ((Number)m.getOrDefault("cycleProbability", 0.05)).doubleValue();
        return new ComplexityController(seed,nodeCount,depth,branching,cycleProb);
    }

    public long getSeed(){ return seed; }
    public int getNodeCount(){ return nodeCount; }
    public int getDepth(){ return depth; }
    public double getBranchingFactor(){ return branchingFactor; }
    public double getCycleProbability(){ return cycleProbability; }
}
