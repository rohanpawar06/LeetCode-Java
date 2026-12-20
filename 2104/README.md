# 2104. Sum of Subarray Ranges

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/sum-of-subarray-ranges/
- **Tags:** Array, Enumeration

## Problem Statement

You are given an integer array `nums`. The range of a subarray is the difference between its maximum and minimum elements. Return the sum of the ranges of all non-empty contiguous subarrays.

## Intuition

Fix the starting index of a subarray and extend its ending index one position at a time. While extending, keep track of the smallest and largest values seen so far. This lets us calculate each subarray's range immediately without scanning the subarray again.

## Approach

1. Initialize the total sum to `0`.
2. Use the outer loop to choose each possible starting index.
3. Initialize the minimum and maximum to the starting element.
4. Use the inner loop to extend the subarray to the right.
5. Update the minimum and maximum with the newly included element.
6. Add `max - min` to the total.
7. Return the total after all subarrays have been considered.

## Algorithm

For each starting index `i`, examine every ending index `j >= i`. Maintain the minimum and maximum for the current subarray `nums[i..j]`, then add their difference to the answer.

## Java Solution

```java
class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;

        for (int i = 0; i < nums.length; i++) {
            int min = nums[i];
            int max = nums[i];

            for (int j = i; j < nums.length; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);

                sum += max - min;
            }
        }

        return sum;
    }
}
```

## Example

**Input:**
```text
nums = [1, 2, 3]
```

The subarrays and their ranges are:

| Subarray | Range |
|---|---:|
| `[1]` | 0 |
| `[1, 2]` | 1 |
| `[1, 2, 3]` | 2 |
| `[2]` | 0 |
| `[2, 3]` | 1 |
| `[3]` | 0 |

**Output:**
```text
4
```

## Key Learning

By fixing a starting index and extending the ending index, the minimum and maximum can be maintained incrementally. This avoids recalculating them for every subarray.

## Complexity Analysis

- **Time Complexity:** `O(n²)` — all possible subarrays are enumerated, with constant-time updates for each extension.
- **Space Complexity:** `O(1)` — only a few variables are used.
- **Language:** Java

## Note

This is the straightforward quadratic solution. The problem can also be optimized using monotonic stacks to calculate the contribution of each element as a subarray minimum and maximum.
