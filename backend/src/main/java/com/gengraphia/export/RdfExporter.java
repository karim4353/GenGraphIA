package com.gengraphia.export;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.tinkerpop.gremlin.structure.Vertex;
import org.apache.tinkerpop.gremlin.structure.Graph;
import org.apache.tinkerpop.gremlin.structure.Edge;

import java.io.FileOutputStream;
import java.io.OutputStream;

/**
 * Minimal exporter converting TinkerGraph to a Jena RDF model (very small mapping for demo).
 */
public class RdfExporter {
    public static void exportTurtle(Graph g, String filePath) throws Exception {
        Model model = ModelFactory.createDefaultModel();
        g.traversal().V().forEachRemaining(v -> {
            String id = v.property("id").orElse("?").toString();
            String label = v.property("label").orElse("Entity").toString();
            model.createResource("http://example.org/node/"+id)
                 .addProperty(model.createProperty("http://www.w3.org/2000/01/rdf-schema#label"), label);
        });
        try(OutputStream out = new FileOutputStream(filePath)){
            model.write(out, "TURTLE");
        }
    }
}
