# 3983. Subsequence After One Replacement

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/subsequence-after-one-replacement/
- **Topics:** Two Pointers, Greedy, String

## Problem Statement

You are given two strings `s` and `t`, consisting of lowercase English letters.

You may choose at most one index in `s` and replace the character at that index with any lowercase English letter.

Return `true` if it is possible to make `s` a subsequence of `t`; otherwise, return `false`.

## Intuition

We need to match the characters of `s` in `t` in the same order. We may change at most one character in `s`, so one character of `s` can match any character at the corresponding position in `t`.

Instead of trying every possible replacement, maintain two progress pointers:

- `i0`: how many characters of `s` have been matched without using a replacement.
- `i1`: how many characters of `s` can be matched when one replacement is available.
- `j`: current position in `t`.

The second pointer is kept at least one character ahead of the first pointer. This reserves the possibility of using the replacement for one character.

## Approach: Greedy + Two Pointers

Scan `t` from left to right.

For each character `t[j]`:

1. If it matches `s[i1]`, advance `i1`.
2. Set `i1 = max(i1, i0 + 1)`. This allows the one replacement to cover the next unmatched character, while preserving the order of the subsequence.
3. If `t[j]` matches `s[i0]`, advance `i0` as well.
4. Advance `j`.

At the end, if `i1 == s.length()`, every character of `s` can be matched in order using at most one replacement.

## Java Solution

```java
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        int i0 = 0;
        int i1 = 0;
        int j = 0;

        while (i1 < m && j < n) {
            if (s.charAt(i1) == t.charAt(j)) {
                i1++;
            }

            i1 = Math.max(i1, i0 + 1);

            if (s.charAt(i0) == t.charAt(j)) {
                i0++;
            }

            j++;
        }

        return i1 == m;
    }
}
```

## Example Walkthrough

**Input:**
```text
s = "cat"
t = "chat"
```

We can match:

- `c` in `s` with `c` in `t`.
- Replace `a` in `s` with `h`, matching the `h` in `t`.
- Match `t` with the final `t`.

The resulting string `"cht"` is a subsequence of `"chat"`.

**Output:**
```text
true
```

## Key Learning

When a subsequence problem allows one modification, tracking progress in two states can avoid trying every possible replacement. Greedy pointer movement lets us process the strings in a single pass.

## Complexity Analysis

- **Time Complexity:** `O(|s| + |t|)` — each pointer moves only forward through its string.
- **Space Complexity:** `O(1)` — only three integer pointers are used.

## Language

Java
