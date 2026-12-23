# 2262. Total Appeal of A String

**Difficulty:** Hard

**LeetCode:** https://leetcode.com/problems/total-appeal-of-a-string/

**Tags:** String, Hash Table, Contribution Technique

## Problem Statement

The appeal of a string is the number of distinct characters in it. Given a string `s`, return the sum of the appeal of every possible non-empty substring of `s`.

## Intuition

Instead of generating every substring, calculate the contribution of each character as we process the string from left to right.

When the character at index `i` is `ch`, the number of new substrings ending at `i` in which this occurrence adds a distinct character is:

`i - last[ch]`

Here, `last[ch]` is the previous index of that character. If it has not appeared before, its last index is `-1`.

Maintain the total appeal of substrings ending at the current index, then add it to the overall answer.

## Approach

1. Create an array to store the last seen index of each lowercase letter.
2. Initialize every entry to `-1`.
3. Traverse the string from left to right.
4. For each character, add `i - last[ch]` to the appeal sum of substrings ending at the current index.
5. Add that current appeal sum to the final answer.
6. Update the character's last seen index.

## Algorithm

- Initialize `current = 0` and `answer = 0`.
- For each index `i`:
  - Find the character index `ch = s.charAt(i) - 'a'`.
  - Update `current += i - last[ch]`.
  - Update `answer += current`.
  - Set `last[ch] = i`.
- Return `answer`.

## Example

**Input:** `s = "abbca"`

The appeal sums of substrings grouped by ending position are:

- Ending at index 0: `1`
- Ending at index 1: `1 + 2 = 3`
- Ending at index 2: `1 + 2 + 1 = 4`
- Ending at index 3: `1 + 2 + 2 + 3 = 8`
- Ending at index 4: `1 + 2 + 2 + 3 + 4 = 12`

**Output:** `1 + 3 + 4 + 8 + 12 = 28`

## Key Learning

The contribution technique lets us count the effect of each new character without explicitly generating all substrings. Tracking the previous occurrence prevents counting a character as new when it already exists in a substring.

## Complexity

Let `n` be the length of the string.

- **Time Complexity:** `O(n)`, because the string is traversed once.
- **Space Complexity:** `O(1)`, because the last occurrence array has a fixed size of 26.

## Language

Java
