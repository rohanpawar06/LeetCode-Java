# 2053. Kth Distinct String in an Array

**Difficulty:** Easy

**LeetCode:** https://leetcode.com/problems/kth-distinct-string-in-an-array/

**Tags:** Array, Hash Table, String, Counting

## Problem Statement

You are given an array of strings `arr` and an integer `k`. A string is distinct if it appears exactly once in the array.

Return the `k`th distinct string in the order in which the strings appear in the array. If there are fewer than `k` distinct strings, return an empty string.

## Intuition

We need to know which strings appear exactly once, but we must preserve their original order.

Use a `HashMap` to count how many times each string appears. Then traverse the original array again and count only strings whose frequency is one.

## Approach

1. Create a `HashMap` to store each string's frequency.
2. Traverse the array and count every string.
3. Traverse the original array again.
4. Whenever a string has frequency one, decrease `k).
5. When `k` becomes zero, return that string.
6. If no such string is found, return an empty string.

## Algorithm

- Count frequencies using `map.getOrDefault(s, 0) + 1`.
- Iterate through `arr` in its original order.
- For each string with frequency one, decrement `k`.
- Return the string when `k == 0`.
- Return `""` if the traversal finishes first.

## Example

**Input:** `arr = ["d","b","c","b","c","a"], k = 2`

The strings appearing exactly once, in original order, are `["d", "a"]`.

**Output:** `"a"`

## Key Learning

A frequency map identifies distinct strings, while a second traversal of the original array preserves their order. A set alone does not provide the frequency information required by this problem.

## Complexity

Let `n` be the number of strings and `L` the maximum string length.

- **Time Complexity:** `O(n * L)` on average for hashing and comparing strings across the two traversals.
- **Space Complexity:** `O(n * L)` for storing the strings and their frequencies in the map.

## Language

Java
