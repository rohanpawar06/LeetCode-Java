# 1961. Check If String Is a Prefix of Array

- **Difficulty:** Easy
- **LeetCode:** https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
- **Tags:** String, Array

## Problem Statement

You are given a string `s` and an array of strings `words`. Return `true` if `s` is a prefix string of `words`.

A prefix string is formed by concatenating one or more words from the beginning of the array, in their original order, to make exactly `s`.

## Intuition

Build a string by appending words from the beginning of the array. After each append, check whether the constructed string is still a prefix of `s`.

If it becomes longer than `s` or no longer matches the beginning of `s`, the answer is `false`. If its length becomes equal to the length of `s`, the answer is `true`.

## Approach

1. Create a `StringBuilder` to construct the prefix.
2. Traverse the words array from the first word.
3. Append the current word to the builder.
4. Return `false` if the constructed string is longer than `s`.
5. Check whether `s` starts with the constructed string. If not, return `false`.
6. If both lengths are equal, return `true`.
7. If all words are processed without an exact match, return `false`.

## Algorithm

Append words in order and compare the accumulated string with the corresponding prefix of `s`. Stop as soon as a mismatch or excess length is found.

## Java Solution

```java
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            sb.append(word);

            if (sb.length() > s.length()) {
                return false;
            }

            if (!s.startsWith(sb.toString())) {
                return false;
            }

            if (sb.length() == s.length()) {
                return true;
            }
        }

        return false;
    }
}
```

## Example

**Input:**
```text
s = "iloveleetcode"
words = ["i", "love", "leetcode", "apples"]
```

**Output:**
```text
true
```

**Explanation:** Concatenating the first three words produces `"iloveleetcode"`, which is exactly `s`.

## Key Learning

A prefix must begin at the first character and preserve the original order. `StringBuilder` efficiently builds the candidate by appending words one at a time.

## Complexity Analysis

- **Time Complexity:** `O(L²)` in the worst case for this implementation, where `L` is the length of `s`, because repeated prefix checks may scan the accumulated characters.
- **Space Complexity:** `O(L)` for the `StringBuilder`.
- **Language:** Java
