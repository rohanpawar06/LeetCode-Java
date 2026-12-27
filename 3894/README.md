# 3894. Traffic Signal Color

**Difficulty:** Easy

**LeetCode:** https://leetcode.com/problems/traffic-signal-color/

**Tags:** Math, String, Simulation

## Problem Statement

You are given an integer `timer`, representing the remaining time in seconds on a traffic signal. Return the current signal color according to these rules:

- If `timer == 0`, return `"Green"`.
- If `timer == 30`, return `"Orange"`.
- If `30 < timer <= 90`, return `"Red"`.
- Otherwise, return `"Invalid"`.

## Intuition

The signal color depends only on the value of `timer`. We can directly check the three valid conditions. If none matches, the value is invalid.

## Approach

Use an `if-else` structure to check each condition and return its corresponding string.

## Algorithm

1. If `timer` is 0, return `"Green"`.
2. If `timer` is 30, return `"Orange"`.
3. If `timer` is greater than 30 and at most 90, return `"Red"`.
4. Otherwise, return `"Invalid"`.

## Example

**Input:** `timer = 60`

Since `30 < 60 <= 90`, the signal is red.

**Output:** `"Red"`

## Key Learning

Use equality checks for exact values and a pair of comparison operators for a range. The upper boundary is inclusive, while the lower boundary is exclusive.

## Complexity

- **Time Complexity:** `O(1)), because only a fixed number of conditions are checked.
- **Space Complexity:** `O(1)), because no additional data structure is used.

## Language

Java
