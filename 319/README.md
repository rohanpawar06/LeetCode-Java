# 319. Bulb Switcher

**Difficulty:** Medium

**LeetCode:** https://leetcode.com/problems/bulb-switcher/

**Tags:** Math, Brainteaser

## Problem Statement

There are `n` bulbs that are initially off. In the first round, every bulb is toggled. In the second round, every second bulb is toggled. In the third round, every third bulb is toggled, and this continues until round `n`.

Return the number of bulbs that remain on after all rounds.

## Intuition

A bulb at position `x` is toggled once for every positive divisor of `x`.

Most divisors occur in pairs. For example, the divisors of 12 are `1, 2, 3, 4, 6, 12`, so bulb 12 is toggled an even number of times and ends off.

A perfect square has one divisor paired with itself. For example, the divisors of 9 are `1, 3, 9`. It has an odd number of divisors, so bulb 9 ends on.

Therefore, exactly the bulbs at perfect-square positions remain on.

## Approach

Count the perfect squares that are less than or equal to `n`. Their count is the integer part of the square root of `n`.

## Algorithm

1. Calculate the square root of `n`.
2. Convert it to an integer to get the floor value.
3. Return that value.

## Example

**Input:** `n = 10`

Perfect-square positions are `1, 4, 9`.

**Output:** `3`

## Key Learning

A bulb is on only when its position has an odd number of divisors. This happens precisely for perfect squares, allowing the simulation to be replaced by a direct mathematical calculation.

## Complexity

- **Time Complexity:** `O(1)`
- **Space Complexity:** `O(1)`

## Language

Java
