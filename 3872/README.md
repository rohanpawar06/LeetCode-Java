# 3872. Longest Arithmetic Sequence After Changing at Most One Element

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
- **Tags:** Array, Dynamic Programming, Prefix and Suffix

## Problem Statement

You are given an integer array `nums`. You may replace at most one element with any integer. Return the maximum length of a contiguous subarray that can be made arithmetic.

A subarray is arithmetic when the difference between every pair of consecutive elements is the same.

## Intuition

First find the longest arithmetic subarray ending at every index and the longest arithmetic subarray starting at every index.

When replacing an element, there are three possibilities:
1. Extend an arithmetic subarray from the left.
2. Extend an arithmetic subarray from the right.
3. Connect arithmetic subarrays on both sides using the replaced element.

To connect both sides, the replacement must be the integer midpoint of its two neighbors. The common difference on each side must also match the difference created by that midpoint.

## Approach

Build four arrays:
- `leftLen[i]`: length of the longest arithmetic subarray ending at index `i`.
- `leftDiff[i]`: common difference of that subarray.
- `rightLen[i]`: length of the longest arithmetic subarray starting at index `i`.
- `rightDiff[i]`: common difference of that subarray.

First calculate the left arrays in a left-to-right pass and record the best arithmetic subarray without replacement. If its length is already `n`, return `n`.

Otherwise, increment the answer by one because an existing longest arithmetic subarray can be extended by changing an element immediately before or after it.

Next calculate the right arrays. For each interior index as the replaced element, check whether the difference between its neighbors is even. If it is, the required common difference is half that difference. Use the left and right lengths when their common differences match the required difference.

## Algorithm

1. Initialize the left DP arrays and calculate arithmetic runs ending at each index.
2. Track the longest run without making a replacement.
3. If the entire array is already arithmetic, return its length.
4. Increase the answer by one to account for extending an existing run.
5. Calculate the right DP arrays in reverse order.
6. For each interior index, calculate the required difference between its neighbors.
7. If the required difference is an integer, try extending from the left, extending from the right, and joining both sides.
8. Return the maximum length.

## Java Solution

```java
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] leftLen = new int[n];
        int[] rightLen = new int[n];
        int[] leftDiff = new int[n];
        int[] rightDiff = new int[n];

        leftLen[0] = 1;
        int answer = 1;

        for (int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i - 1];
            leftDiff[i] = diff;

            if (i > 1 && leftDiff[i - 1] == diff) {
                leftLen[i] = leftLen[i - 1] + 1;
            } else {
                leftLen[i] = 2;
            }

            answer = Math.max(answer, leftLen[i]);
        }

        if (answer == n) {
            return n;
        }

        answer++;
        rightLen[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            int diff = nums[i + 1] - nums[i];
            rightDiff[i] = diff;

            if (i < n - 2 && rightDiff[i + 1] == diff) {
                rightLen[i] = rightLen[i + 1] + 1;
            } else {
                rightLen[i] = 2;
            }
        }

        for (int i = 1; i < n - 1; i++) {
            int difference = nums[i + 1] - nums[i - 1];

            if (difference % 2 != 0) {
                continue;
            }

            int diff = difference / 2;

            if (leftDiff[i - 1] == diff) {
                answer = Math.max(answer, leftLen[i - 1] + 2);
            }

            if (rightDiff[i + 1] == diff) {
                answer = Math.max(answer, rightLen[i + 1] + 2);
            }

            if (leftDiff[i - 1] == diff &&
                rightDiff[i + 1] == diff) {
                answer = Math.max(
                    answer,
                    leftLen[i - 1] + rightLen[i + 1] + 1
                );
            }
        }

        return answer;
    }
}
```

## Examples

**Example 1**

```text
Input: nums = [9,7,5,10,1]
Output: 5
```

Replace `10` with `3`. The array becomes `[9,7,5,3,1]`, whose common difference is `-2`.

**Example 2**

```text
Input: nums = [1,2,6,7]
Output: 3
```

Replace the first element with `-2`. The subarray `[-2,2,6]` has common difference `4`.

## Key Learning

Prefix and suffix DP can efficiently track arithmetic runs on both sides of a position. A single replacement can extend one run or connect two runs, provided the midpoint and common-difference conditions are satisfied.

## Complexity Analysis

- **Time Complexity:** `O(n)` — a constant number of linear traversals.
- **Space Complexity:** `O(n)` — four auxiliary arrays.
- **Language:** Java
