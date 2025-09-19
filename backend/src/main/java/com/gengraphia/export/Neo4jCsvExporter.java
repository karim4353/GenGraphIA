package com.gengraphia.export;

import org.apache.tinkerpop.gremlin.structure.Graph;
import org.apache.tinkerpop.gremlin.structure.Vertex;
import java.io.FileWriter;
import java.io.PrintWriter;

/**
 * Creates simple nodes.csv and rels.csv compatible with Neo4j import tools.
 */
public class Neo4jCsvExporter {
    public static void exportCsv(Graph g, String dir) throws Exception {
        try(PrintWriter nodes = new PrintWriter(new FileWriter(dir+"/nodes.csv"));
            PrintWriter rels = new PrintWriter(new FileWriter(dir+"/rels.csv"))) {
            nodes.println("id:ID,label,prop_label");
            g.traversal().V().forEachRemaining(v -> {
                try {
                    String id = v.property("id").orElse("?").toString();
                    String label = v.property("label").orElse("Entity").toString();
                    nodes.println(id + ",Entity,\"" + label + "\""); 
                } catch(Exception e){}
            });
            rels.println(":START_ID,:END_ID,relationship");
            g.traversal().E().forEachRemaining(e -> {
                try {
                    String s = e.outVertex().property("id").orElse("?").toString();
                    String t = e.inVertex().property("id").orElse("?").toString();
                    rels.println(s + "," + t + ",relatedTo");
                } catch(Exception ex){}
            });
        }
    }
}
