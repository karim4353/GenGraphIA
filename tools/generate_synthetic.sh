#!/usr/bin/env bash
# Generate multiple datasets with varying complexity (placeholder)
for n in 20 50 100; do
  cp sample_output/sample_supply_chain.ttl out/sample_ttl_${n}.ttl || true
done
echo "Generated synthetic datasets (placeholders)"
