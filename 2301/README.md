# 2301. Match Substring After Replacement

**Difficulty:** Hard  
**LeetCode:** [2301. Match Substring After Replacement](https://leetcode.com/problems/match-substring-after-replacement/)  
**Topics:** Array, String, Graph, Depth-First Search

---

## Problem Statement

You are given two strings, `s` and `sub`, and a 2D character array `mappings` where each element `mappings[i] = [old, new]` represents a character replacement from `old` to `new`.

You can replace characters in `sub` using the given mappings any number of times. Determine whether `sub` can be transformed into a substring of `s`.

Return `true` if such a transformation is possible; otherwise, return `false`.

A replacement can be part of a chain. For example, if `a` can be changed to `b` and `b` can be changed to `c`, then `a` can ultimately be changed to `c`.

---

## Intuition

A character in `sub` can match a character in `s` if:
- Both characters are already equal, or
- The character in `sub` can be converted into the character in `s` through one or more replacement mappings.

This is a graph reachability problem. Treat each character as a vertex and each mapping as a directed edge. We need to know whether one character can reach another.

Since the character set is limited to ASCII, we can use a fixed-size adjacency matrix and Floyd–Warshall to calculate reachability between every pair of characters.

---

## Approach: Graph + Floyd–Warshall

1. Create a boolean matrix `canReplace[128][128]`.
2. Mark every character as reachable from itself because no replacement is needed when the characters are equal.
3. For each mapping `[old, new]`, mark `canReplace[old][new]` as true.
4. Apply the Floyd–Warshall algorithm to compute transitive reachability:
   - If character `i` can become `k`, and `k` can become `j`, then `i` can become `j`.
5. Slide a window of length `sub.length()` over `s`.
6. For each window, check every position:
   - The window character must be reachable from the corresponding character in `sub`.
7. If every position matches in any window, return `true`. Otherwise, return `false`.

---

## Java Solution

```java
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];

        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }

        for (char[] mapping : mappings) {
            canReplace[mapping[0]][mapping[1]] = true;
        }

        for (int k = 0; k < 128; k++) {
            for (int i = 0; i < 128; i++) {
                for (int j = 0; j < 128; j++) {
                    canReplace[i][j] |= canReplace[i][k] && canReplace[k][j];
                }
            }
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;

            while (j < m && canReplace[sub.charAt(j)][s.charAt(i + j)]) {
                j++;
            }

            if (j == m) {
                return true;
            }
        }

        return false;
    }
}
```

---

## Example

**Input:**
```
s = "fool3e7bar"
sub = "leet"
mappings = [["e","3"],["t","7"],["t","8"]]
```

**Output:**
```
true
```

**Explanation:**

The substring `"l3e7"` can match `"leet"`:
- `l` matches `l` directly.
- `e` can be replaced with `3`.
- `e` matches `e` directly.
- `t` can be replaced with `7`.

Therefore, the transformed pattern matches a substring of `s`.

---

## Key Learning

Replacement mappings form a directed graph. When multiple replacements can be chained, direct lookup is not enough; we need transitive reachability. Floyd–Warshall efficiently computes reachability for a small, fixed character set.

---

## Complexity Analysis

Let:
- `n` be the length of `s`.
- `m` be the length of `sub`.
- `C = 128` be the ASCII character-set size.

- **Time Complexity:** `O(C^3 + (n - m + 1) × m)`. Floyd–Warshall takes `O(C^3)`, and checking all possible windows takes `O((n - m + 1) × m)).
- **Space Complexity:** `O(C^2)` for the reachability matrix. Since `C` is fixed, this is constant auxiliary space.

---

## Language

Java
