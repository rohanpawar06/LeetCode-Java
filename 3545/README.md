# 3545. Minimum Deletions for at Most K Distinct Characters

**Difficulty:** Easy

**LeetCode:** https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/

**Tags:** String, Greedy, Sorting, Frequency Counting

## Problem Statement

Given a string `s and an integer `k`, delete the minimum number of characters so that the resulting string contains at most `k` distinct characters.

## Intuition

To minimize deletions, keep the characters that occur most frequently. Remove the characters with the smallest frequencies first because deleting one of them removes an entire distinct character at the lowest possible cost.

## Approach

1. Count the frequency of each lowercase English letter.
2. Sort the frequency array in ascending order.
3. Count how many distinct characters appear.
4. While the number of distinct characters is greater than `k`, delete all occurrences of the least frequent remaining character.
5. Return the total number of deleted characters.

## Algorithm

- Create a frequency array of size 26.
- Count each character in the string.
- Sort the array.
- Iterate through the sorted frequencies from smallest to largest.
- Add each positive frequency to the deletion count until at most `k` distinct characters remain.

## Example

**Input:** `s = "aabbcc", k = 2`

**Frequencies:** `a = 2, b = 2, c = 2`

We must remove one distinct character. Deleting any one character completely costs 2 deletions.

**Output:** `2`

## Key Learning

When the goal is to reduce the number of distinct elements with minimum removals, count frequencies and remove the least frequent elements first.

## Complexity

Let `n` be the length of the string.

- **Time Complexity:** `O(n + 26 log 26)`, which simplifies to `O(n)` because the alphabet size is fixed.
- **Space Complexity:** `O(1)`, because the frequency array always contains 26 entries.

## Language

Java
