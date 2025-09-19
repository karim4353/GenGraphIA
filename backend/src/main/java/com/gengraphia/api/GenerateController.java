package com.gengraphia.api;

import org.springframework.web.bind.annotation.*;
import com.gengraphia.generator.*;
import com.gengraphia.export.*;
import java.nio.file.Paths;

/**
 * Minimal REST endpoints to start a generation job and fetch sample export.
 */
@RestController
@RequestMapping("/api")
public class GenerateController {
    @PostMapping("/generate")
    public String generate(@RequestBody java.util.Map<String,Object> payload) throws Exception {
        ComplexityController cc = ComplexityController.fromMap(payload);
        GraphGenerator gen = new GraphGenerator(cc);
        var g = gen.generate();
        String outDir = "out";
        java.nio.file.Files.createDirectories(Paths.get(outDir));
        RdfExporter.exportTurtle(g, outDir+"/sample_output.ttl");
        JsonLdExporter.export(g, outDir+"/sample_output.jsonld");
        Neo4jCsvExporter.exportCsv(g, outDir);
        return "ok";
    }

    @GetMapping("/health")
    public String health(){ return "ok"; }
}
