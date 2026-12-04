# 3884. First Matching Character From Both Ends

**Difficulty:** Easy  
**LeetCode:** [3884. First Matching Character From Both Ends](https://leetcode.com/problems/first-matching-character-from-both-ends/)  
**Topics:** String, Two Pointers

---

## Problem Statement

You are given a string `s` of length `n`. Return the smallest index `i` such that:

```
s[i] == s[n - i - 1]
```

If no such index exists, return `-1`.

The comparison is between mirrored positions from the beginning and the end of the string.

---

## Intuition

Use two pointers:

- `left` starts at the beginning of the string.
- `right` starts at the end of the string.

Compare the characters at these positions and move both pointers towards the center.

Because we move from the outside inward, the first match gives the smallest valid index.

For an odd-length string, the middle character is compared with itself, so it always matches. This also means a single-character string returns `0`.

---

## Approach

1. Initialize `left = 0` and `right = s.length() - 1`.
2. While `left <= right`:
   - If `s.charAt(left) == s.charAt(right)`, return `left`.
   - Otherwise, increment `left` and decrement `right`.
3. If no matching mirrored pair is found, return `-1`.

---

## Java Solution

```java
class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left <= right) {
            if (s.charAt(left) == s.charAt(right)) {
                return left;
            }

            left++;
            right--;
        }

        return -1;
    }
}
```

---

## Example 1

**Input:**
```
s = "abcacbd"
```

**Explanation:**

- Index 0: `'a' != 'd'`
- Index 1: `'b' == 'b'`

The first matching index is `1`.

**Output:**
```
1
```

## Example 2

**Input:**
```
s = "abc"
```

At index 0, `'a' != 'c'`. At index 1, the middle character is compared with itself, so it matches.

**Output:**
```
1
```

## Example 3

**Input:**
```
s = "abcdab"
```

Every mirrored pair is different, so no matching index exists.

**Output:**
```
-1
```

## Edge Case: Single Character

**Input:**
```
s = "a"
```

Here, `left = 0` and `right = 0`. The character is compared with itself, so the method returns `0`.

---

## Key Learning

- Two pointers can compare mirrored positions efficiently.
- Always include the middle position for odd-length strings.
- Scanning from the outside inward ensures the first match is the smallest index.

---

## Complexity Analysis

- **Time Complexity:** `O(n)` — each mirrored pair is checked at most once.
- **Space Complexity:** `O(1)` — only two pointers are used.

---

## Language

Java
