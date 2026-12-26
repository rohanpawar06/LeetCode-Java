# 3842. Toggle Light Bulbs

**Difficulty:** Easy

**LeetCode:** https://leetcode.com/problems/toggle-light-bulbs/

**Tags:** Array, Hash Table, Sorting, Simulation

## Problem Statement

There are 100 light bulbs, initially switched off. You are given a list of integers `bulbs`, where each value represents a bulb number. For each value, toggle that bulb: switch it on if it is off, or switch it off if it is on.

Return the bulb numbers that remain on, sorted in ascending order.

## Intuition

A `HashSet` can represent the bulbs that are currently ON.

- If a bulb is already in the set, it is ON, so remove it.
- If a bulb is not in the set, it is OFF, so add it.

After processing all values, the set contains exactly the bulbs that remain ON. Since a `HashSet` does not maintain sorted order, copy its values into a list and sort the list.

## Approach

1. Create an empty `HashSet`.
2. Traverse the input list.
3. For each bulb, remove it if it is already present; otherwise, add it.
4. Convert the set into an `ArrayList`.
5. Sort the result in ascending order and return it.

## Algorithm

- Initialize an empty set named `set`.
- For every bulb:
  - If `set` contains the bulb, remove it.
  - Otherwise, add it.
- Create a list from the set.
- Sort the list using `Collections.sort()`.
- Return the sorted list.

## Example

**Input:** `bulbs = [10, 30, 20, 10]`

Toggle operations:

- Toggle 10: `[10]`
- Toggle 30: `[10, 30]`
- Toggle 20: `[10, 20, 30]`
- Toggle 10 again: `[20, 30]`

**Output:** `[20, 30]`

## Key Learning

Every bulb starts OFF, and each occurrence toggles its state. A bulb remains ON exactly when it appears an odd number of times. A set supports this toggle behavior with average constant-time insertion, lookup, and removal.

A `LinkedHashSet` preserves insertion order, not ascending numeric order, so it does not remove the need to sort the result.

## Complexity

Let `n` be the number of input entries and `k` the number of bulbs that remain ON.

- **Time Complexity:** `O(n + k log k)` on average, including sorting the final list.
- **Space Complexity:** `O(k)` for the set and result list.

## Language

Java
