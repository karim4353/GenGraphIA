package com.gengraphia.export;

import java.io.FileWriter;
import java.io.Writer;
import org.apache.tinkerpop.gremlin.structure.Graph;

/**
 * Very small JSON-LD exporter built from node properties (demo output).
 */
public class JsonLdExporter {
    public static void export(Graph g, String path) throws Exception {
        try(Writer w = new FileWriter(path)){
            w.write("{\n  \"@context\": {\"label\": \"rdfs:label\"},\n  \"nodes\": [\n");
            g.traversal().V().forEachRemaining(v -> {
                try {
                    String id = v.property("id").orElse("?").toString();
                    String label = v.property("label").orElse("Entity").toString();
                    w.write(String.format("    {\"id\":\"%s\", \"label\":\"%s\"},\n", id, label));
                } catch(Exception e){}
            });
            w.write("  ]\n}\n");
        }
    }
}
