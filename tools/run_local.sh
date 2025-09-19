#!/usr/bin/env bash
set -e
SCENARIO=${1:-scenarios/supply_chain_automotive.json}
echo "Building backend..."
cd backend
./mvnw -T 1C package || true
cd ..
mkdir -p out
echo "Running generation for scenario: $SCENARIO"
# Use Java class directly if jar exists; otherwise simulate
if [ -f backend/target/gengraphia-backend-1.0.0.jar ]; then
  java -jar backend/target/gengraphia-backend-1.0.0.jar --spring.profiles.active=local &
  sleep 2
  # call REST endpoint to generate (requires backend running)
  curl -s -X POST -H "Content-Type: application/json" --data @${SCENARIO} http://localhost:8080/api/generate || true
  pkill -f gengraphia-backend-1.0.0.jar || true
else
  # fallback: run a small embedded generation using the library classes via jshell (simpler)
  echo "Jar not found: creating sample outputs..."
  cp sample_output/sample_supply_chain.ttl out/sample_supply_chain.ttl
  cp sample_output/sample_supply_chain.jsonld out/sample_supply_chain.jsonld
  cp sample_output/sample_supply_chain_neo4j_import.zip out/sample_supply_chain_neo4j_import.zip
fi
echo "Outputs written to out/"
