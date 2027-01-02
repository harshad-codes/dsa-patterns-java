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

## Day 2: Pair Finder
- Signal: Need two values that sum to target; at x, the partner is forced.
- Brute force: Compare every pair. O(n^2).
- Bottleneck: Repeatedly searching for the partner value.
- Tool: HashMap, seen value -> index.
- Invariant: Before index i, the map stores values seen before i.
- Order: Compute needed = target - arr[i] -> check map -> store current.
- Mistake: Reversed map (index -> value); checking only the previous element.
- Complexity: O(n) average time, O(n) space.
- Redo: 2027-01-01 and 2027-01-07, without looking.

## Day 3 — Count the Pairs

- Signal: count pairs (i < j) with arr[i] + arr[j] == target.
- Brute force: check every pair. O(n^2).
- Bottleneck: repeatedly searching for the partner value.
- Tool: HashMap, value -> frequency.
- Invariant: before index i, freq stores counts of values seen before i.
- Order: pairs += freq[needed], then increment freq[arr[i]].
- Mistake: using pairs++ instead of adding freq[needed]; also reading freq[needed] while updating freq[arr[i]].
- Complexity: O(n) average time, O(n) space.
- Redo: 2027-01-02, 2027-01-08.

## Day 4 — Count Pairs With Absolute Difference K

- Signal: count pairs (i < j) with |nums[i] - nums[j]| == k.
- Brute force: check every pair. O(n^2).
- Bottleneck: repeatedly searching for partner values.
- Tool: HashMap, value -> frequency.
- Invariant: before index i, freq stores counts of values seen before i.
- Order: pairs += freq[x+k] + freq[x-k], then increment freq[x].
- Mistake: k = 0 makes both partners the same key, so guard it to avoid double counting. Also redo trace added freq[current] instead of freq[needed].
- Complexity: O(n) average time, O(n) space.
- Redo: 2027-01-03, 2027-01-09.