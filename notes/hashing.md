# Hashing

## Core question
What information from the past would let me decide instantly,
instead of searching again?

## Day 1: Nearby Repeat
- Signal: Same value within distance k; I need to know where I last saw it.
- Brute force: Compare every pair. O(n^2).
- Bottleneck: Repeatedly searching for a value I already passed.
- Tool: HashMap, value -> latest index.
- Invariant: Before index i, the map stores the latest occurrence
  of each value seen before i.
- Order: Check -> compare distance -> update.
- Mistake: Counting steps instead of using j - i; put outside the loop.
- Redo: 2026-12-31 and 2027-01-06, without looking.
