# 3500. Minimum Cost to Divide Array Into Subarrays

- **Difficulty:** Hard
- **LeetCode:** https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/
- **Tags:** Array, Dynamic Programming, Prefix Sum

## Problem Statement

You are given two integer arrays, `nums` and `cost`, of equal length, and an integer `k`. Divide the arrays into contiguous, non-empty subarrays using the same partition boundaries. The cost of a subarray is based on the prefix sum of `nums` through its ending index, the number of subarrays created so far, and the sum of `cost` over that subarray. Return the minimum total cost.

## Intuition

Use prefix sums to calculate the sum of either array over any range in constant time.

Define `dp[i]` as the minimum total cost for dividing the suffix that starts at index `i`. If the first subarray of this suffix ends at index `j`, its contribution uses the prefix sum of `nums` through `j` and the sum of `cost[i..j]`. The additional `k` contribution applies to all cost values remaining in the suffix. Then add the optimal answer for the suffix starting at `j + 1`.

## Approach

1. Build `prefixNums`, where `prefixNums[x]` is the sum of `nums[0..x-1]`.
2. Build `prefixCost`, where `prefixCost[x]` is the sum of `cost[0..x-1]`.
3. Define `dp[i]` as the minimum cost to partition the suffix beginning at index `i`.
4. Iterate `i` from right to left.
5. Try every possible ending index `j` for the first subarray.
6. Calculate the current subarray's contribution using prefix sums, add `dp[j + 1]`, and keep the minimum.
7. Return `dp[0]`.

## Algorithm

For every suffix starting at `i`, try all subarrays `[i..j]` as its first partition:

```text
segmentCost =
    prefixNums[j + 1] * (prefixCost[j + 1] - prefixCost[i])
    + k * (prefixCost[n] - prefixCost[i])

candidate = segmentCost + dp[j + 1]
dp[i] = minimum of all candidates
```

The `k` term is applied to the total cost sum of the remaining suffix. As the DP advances to later suffixes, this accounts for the increasing partition number of each subsequent segment.

## Java Solution

```java
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            dp[i] = Long.MAX_VALUE;

            for (int j = i; j < n; j++) {
                long currentCost =
                    prefixNums[j + 1] * (prefixCost[j + 1] - prefixCost[i])
                    + (long) k * (prefixCost[n] - prefixCost[i])
                    + dp[j + 1];

                dp[i] = Math.min(dp[i], currentCost);
            }
        }

        return dp[0];
    }
}
```

## Examples

**Example 1**

```text
nums = [3,1,4]
cost = [4,6,6]
k = 1
Output: 110
```

One optimal partition is `[3,1]` and `[4]`, with total cost `110`.

**Example 2**

```text
nums = [4,8,5,1,14,2,2,12,1]
cost = [7,2,8,4,2,2,1,1,2]
k = 7
Output: 985
```

## Key Learning

Prefix sums make range-sum calculations constant time. A suffix DP can then try every possible first partition and combine its cost with the optimal solution for the remaining suffix.

## Complexity Analysis

- **Time Complexity:** `O(n²)` — each starting index tries every possible ending index.
- **Space Complexity:** `O(n)` — two prefix-sum arrays and one DP array.
- **Language:** Java
