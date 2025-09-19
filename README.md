# GenGraphIA — Intelligent Generator of Semantic Graph Data Using AI & Ontologies

**ETHICS & DATA NOTICE:** GenGraphIA generates synthetic and anonymized datasets intended for testing and research only. No real personal data is used. When integrating with production systems or real datasets, follow applicable laws, data protection rules (GDPR), and internal privacy policies. Use of external AI services (OpenAI/HuggingFace) requires review and consent for any data shared with third-party APIs. Use `$[PLACEHOLDER]` tokens for API keys and do not commit secrets to the repository.

GenGraphIA is a starter project that creates synthetic semantic graphs (RDF/OWL/JSON-LD and optional property-graph CSVs) using a blend of procedural rules and optional AI-driven enrichment. It includes a Java 17 backend library + CLI, a small React preview UI, sample scenarios and outputs, benchmarks, and CI scaffolding.

Quickstart (5–10 minutes)
1. Unzip the project and change into the backend directory.
2. Build the backend JAR: `./mvnw -T 1C package` (or `mvn -T 1C package` if you have Maven).
3. Run the local tools script to generate a sample: `./tools/run_local.sh scenarios/supply_chain_automotive.json`.
4. Start the UI: `cd ui && npm install && npm start` and open `http://localhost:3000`.
5. Inspect outputs in `out/` (Turtle, JSON-LD, CSV) and run benchmarks with `bench/scripts/run_bench.sh`.

Safety & keys
- The AI integration looks for `OPENAI_API_KEY` or `HUGGINGFACE_TOKEN`. Use `$[PLACEHOLDER]` in examples. If not provided, a deterministic template fallback is used.

See `docs/` for architecture, usage, and security guidance.
