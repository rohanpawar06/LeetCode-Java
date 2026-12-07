# 2086. Minimum Number of Food Buckets to Feed the Hamsters

**Difficulty:** Medium  
**LeetCode:** [2086. Minimum Number of Food Buckets to Feed the Hamsters](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/)  
**Topics:** String, Greedy

---

## Problem Statement

You are given a string `hamsters` consisting of:
- `H`: a hamster.
- `.`: an empty cell where a food bucket can be placed.

A bucket placed in an empty cell can feed the hamster immediately to its left and the hamster immediately to its right.

Return the minimum number of buckets needed to feed every hamster. If it is impossible to feed every hamster, return `-1`.

---

## Intuition

Use a greedy strategy and scan from left to right.

For each hamster:
1. If there is already a bucket on its left, it is fed.
2. Otherwise, prefer placing a bucket on its right if that cell is empty.
3. If the right cell is unavailable, try placing a bucket on its left.
4. If neither side can hold a bucket, it is impossible.

Placing a bucket on the right is preferred because it may also feed the next hamster.

---

## Approach

1. Convert the input string into a character array so bucket placements can be marked.
2. Traverse every position from left to right.
3. When the current character is `H`:
   - If the previous position contains `B`, skip this hamster because it is already fed.
   - Otherwise, if the next position is `.`, place a bucket there and increment the answer.
   - Otherwise, if the previous position is `.`, place a bucket there and increment the answer.
   - If neither position is available, return `-1`.
4. Return the number of buckets placed.

---

## Java Solution

```java
class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                } else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}
```

---

## Example 1

**Input:**
```
hamsters = "H.H"
```

**Output:**
```
1
```

**Explanation:**

Place one bucket between the two hamsters:

```
H B H
```

Both hamsters can use the same bucket.

---

## Example 2

**Input:**
```
hamsters = "H"
```

**Output:**
```
-1
```

**Explanation:** There is no empty cell next to the hamster, so it cannot be fed.

---

## Key Learning

Greedy placement can minimize resources when a choice can satisfy the current requirement and potentially a future one. Here, placing a bucket to the right first can feed the current hamster and may also feed the next hamster.

---

## Complexity Analysis

Let `n` be the length of the input string.

- **Time Complexity:** `O(n)` because each position is visited once.
- **Space Complexity:** `O(n)` for the character array used to mark bucket placements.

---

## Language

Java
