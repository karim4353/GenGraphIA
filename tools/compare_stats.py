#!/usr/bin/env python3
# Very small comparator that prints counts of lines in TTL files
import glob
for f in glob.glob('out/*.ttl'):
    with open(f) as fh:
        print(f, sum(1 for _ in fh))
