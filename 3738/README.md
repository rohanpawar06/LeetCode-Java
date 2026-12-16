# 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/
- **Tags:** Array, Dynamic Programming

## Problem Statement

You are given an integer array `nums`. You may replace at most one element with any integer. Return the maximum length of a contiguous subarray that can be made non-decreasing after this replacement.

A subarray is non-decreasing when every element is greater than or equal to the element before it.

## Intuition

For each index, calculate:
- The longest non-decreasing subarray ending at that index.
- The longest non-decreasing subarray starting at that index.

If we replace the element at index `i`, we may be able to join the valid subarray on its left with the valid subarray on its right. This is possible when the left neighbor is less than or equal to the right neighbor.

## Approach

Build two DP arrays:
- `left[i]`: length of the longest non-decreasing subarray ending at `i`.
- `right[i]`: length of the longest non-decreasing subarray starting at `i`.

Then consider each index as the element to replace:
- If it is an endpoint, extend the valid run on the other side by one.
- If both neighbors exist and `nums[i - 1] <= nums[i + 1]`, join the left and right runs with the replaced element.
- Otherwise, only one side can be joined to the replaced element, so take the better side.

The answer also considers the original left and right runs, which covers using no replacement.

## Algorithm

1. Initialize both DP arrays with 1.
2. Traverse left to right to calculate `left`.
3. Traverse right to left to calculate `right`.
4. Initialize the answer with the longest values in either array.
5. Try replacing each index and calculate the best possible joined length.
6. Return the maximum length.

## Java Solution

```java
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] = 1;
            right[i] = 1;
        }

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int answer = 1;

        for (int i = 0; i < n; i++) {
            answer = Math.max(answer, left[i]);
            answer = Math.max(answer, right[i]);
        }

        for (int i = 0; i < n; i++) {
            int l = (i > 0) ? left[i - 1] : 0;
            int r = (i < n - 1) ? right[i + 1] : 0;

            if (i > 0 && i < n - 1 && nums[i - 1] > nums[i + 1]) {
                answer = Math.max(answer, Math.max(l + 1, r + 1));
            } else {
                answer = Math.max(answer, l + r + 1);
            }
        }

        return answer;
    }
}
```

## Example

Consider:

```text
nums = [1, 2, 3, 1, 2]
```

Replace the element at index 3 (`1`) with `3`:

```text
[1, 2, 3, 3, 2]
```

The subarray `[1, 2, 3, 3]` is non-decreasing, so its length is 4.

## Key Learning

Prefix and suffix DP arrays can describe the best valid subarray on either side of a chosen index. Replacing one element can connect both sides when the neighboring values are in non-decreasing order.

## Complexity Analysis

- **Time Complexity:** `O(n)` — a constant number of linear traversals.
- **Space Complexity:** `O(n)` — two DP arrays.
- **Language:** Java
