#!/usr/bin/env bash
# Thin CLI to run a generation scenario using the backend JAR (or local classpath during dev).
SCENARIO=$1
if [ -z "$SCENARIO" ]; then
  echo "Usage: $0 scenarios/your_scenario.json"
  exit 1
fi
java -cp backend/target/gengraphia-backend-1.0.0.jar com.gengraphia.App "${SCENARIO}"
