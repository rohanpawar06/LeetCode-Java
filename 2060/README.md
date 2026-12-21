# 2060. Check if an Original String Exists Given Two Encoded Strings

**Difficulty:** Hard

**LeetCode:** https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/

**Tags:** String, Dynamic Programming, Depth-First Search, Memoization

## Problem Statement

Two strings are encoded by replacing non-empty consecutive groups of lowercase letters with the length of each group. A number can have one, two, or three digits, and adjacent digits can be split into different number groups.

Return `true` if both encoded strings can represent the same original string; otherwise, return `false`.

## Intuition

A number represents an unknown number of letters. While processing both strings, keep track of the difference between the number of unknown letters contributed by the first string and the second string.

- If the difference is positive, the second string must provide letters to match the extra letters from the first string.
- If the difference is negative, the first string must provide letters.
- If the difference is zero, literal letters at the current positions must match.

Since a digit sequence can be split into groups of up to three digits, try each valid one-, two-, and three-digit interpretation.

## Approach

Use DFS with memoization. The state consists of:
- `i`: current index in `s1`.
- `j`: current index in `s2`.
- `diff`: unmatched letter count from `s1` minus unmatched letter count from `s2`.

Store each state in a hash map so the same state is not explored repeatedly.

## Algorithm

1. Start at indices `0, 0` with a difference of `0`.
2. If the current character in either string is a digit, parse one, two, or three consecutive digits and update the difference.
3. If the difference is positive, consume a literal letter from `s2`.
4. If the difference is negative, consume a literal letter from `s1`.
5. If the difference is zero and both current characters are letters, they must be equal; consume both.
6. Return true when both strings are fully processed and the difference is zero.
7. Memoize each state to avoid repeated work.

## Example

**Input:** `s1 = "internationalization", s2 = "i18n"`

**Output:** `true`

Both encoded strings can represent the same original string.

## Key Learning

This problem uses DFS and memoization over two string positions and a balance value. The balance helps compare unknown-length letter groups without constructing the decoded strings.

## Complexity

Let `n` and `m` be the lengths of the two encoded strings, and let `S` be the number of reachable memoized states.

- **Time Complexity:** `O(S)` states, with constant-bounded transitions per state (each digit run has at most three digits).
- **Space Complexity:** `O(S)` for the memoization map and recursion stack.

## Language

Java
