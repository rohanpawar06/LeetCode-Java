# 3964. Minimum Lights to Illuminate a Road

**Difficulty:** Medium

**LeetCode:** https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/

**Tags:** Array, Prefix Sum, Greedy

## Problem Statement

You are given an integer array `lights` of length `n`, representing positions on a road.

- If `lights[i] = v` and `v > 0`, the working bulb at position `i` illuminates positions from `max(0, i - v)` to `min(n - 1, i + v)`, inclusive.
- If `lights[i] = 0`, there is no working bulb at that position.
- You may install additional bulbs. A new bulb at position `j` illuminates positions from `max(0, j - 1)` to `min(n - 1, j + 1)`, inclusive.

Return the minimum number of additional bulbs needed to illuminate every position.

## Intuition

First identify all positions already illuminated by working bulbs. A difference array lets us mark all their coverage intervals in total linear time.

After that, only continuous segments of unilluminated positions need additional bulbs. Each new bulb covers at most three consecutive positions, so a dark segment of length `len` needs at least `ceil(len / 3)` bulbs. This bound can be achieved by placing bulbs to cover consecutive groups of up to three positions.

## Approach

1. Create a difference array of size `n + 1`.
2. For each working bulb, calculate its clamped illumination interval and mark it in the difference array.
3. Add a sentinel at index `n` so a final dark segment is processed by the same loop.
4. Traverse the difference array using a running prefix sum to determine whether each position is already illuminated.
5. Count consecutive unilluminated positions in `len`.
6. Whenever an illuminated position is reached, add `(len + 2) / 3` to the answer and reset `len`.

## Algorithm

For each existing bulb at index `i` with radius `v`:

- Calculate `l = max(0, i - v)`.
- Calculate the exclusive right boundary `r = min(n, i + v + 1)`.
- Increment `diff[l]` and decrement `diff[r]`.

Then:

- Increment `diff[n]` to create the sentinel.
- Compute the running coverage count.
- If coverage is positive, finish the current dark segment using `(len + 2) / 3`.
- Otherwise, increase the dark segment length.
- Return the accumulated answer.

## Example

**Input:** `lights = [0, 0, 0, 0]`

There are no working bulbs, so all four positions are dark.

The minimum number of additional bulbs is:

`ceil(4 / 3) = 2`

For example, place bulbs at positions 1 and 3.

**Output:** `2`

## Key Learning

A difference array efficiently marks many range updates, and a prefix sum reconstructs the coverage at each position. Once existing coverage is known, the remaining task is to cover each maximal dark segment with the minimum number of radius-one bulbs.

## Complexity

Let `n` be the number of road positions.

- **Time Complexity:** `O(n)`, for processing existing bulbs and scanning the difference array.
- **Space Complexity:** `O(n)`, for the difference array.

## Language

Java
