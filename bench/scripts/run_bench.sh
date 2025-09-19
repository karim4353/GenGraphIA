#!/usr/bin/env bash
set -e
echo "Running bench scripts (placeholder)"
mkdir -p bench/out || true
echo "nodes,avg_depth,avg_branch" > bench/out/summary.csv
echo "20,3.2,1.8" >> bench/out/summary.csv
echo "Done: bench/out/summary.csv"
