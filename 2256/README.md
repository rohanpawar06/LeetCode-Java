# 2256. Minimum Average Difference

**Difficulty:** Medium  
**LeetCode:** [2256. Minimum Average Difference](https://leetcode.com/problems/minimum-average-difference/)  
**Topics:** Array, Prefix Sum

---

## Problem Statement

You are given a 0-indexed integer array `nums` of length `n`.

For each index `i`, calculate the absolute difference between:
- The average of the first `i + 1` elements.
- The average of the remaining `n - i - 1` elements.

Both averages are rounded down using integer division. The average of an empty group is considered `0`.

Return the index with the minimum average difference. If multiple indices have the same minimum difference, return the smallest index.

---

## Intuition

Recalculating the left and right sums for every index would take too much time.

Instead, calculate the total sum once and maintain a running prefix sum. At each index:
- The left sum is the running prefix sum.
- The right sum is the total sum minus the left sum.

This allows us to calculate every average difference in constant time per index.

---

## Approach: Prefix Sum

1. Calculate the sum of all array elements using a `long` variable.
2. Initialize `leftSum` to zero and `minDiff` to the largest possible long value.
3. Traverse the array:
   - Add the current element to `leftSum`.
   - Calculate the left average using `leftSum / (i + 1)`.
   - Calculate the right average using `(total - leftSum) / (n - i - 1)`.
   - If the current index is the last index, set the right average to zero.
   - Calculate the absolute difference between the two averages.
4. If the difference is strictly smaller than the minimum found so far, update the minimum and save the current index.
5. Return the saved index.

Using a strict comparison preserves the first index when multiple indices have the same minimum difference.

---

## Java Solution

```java
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int answer = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : (total - leftSum) / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}
```

---

## Example 1

**Input:**
```
nums = [2, 5, 3, 9, 5, 3]
```

**Output:**
```
3
```

**Explanation:**

At index `3`:
- Left part: `[2, 5, 3, 9]`, average = `19 / 4 = 4`.
- Right part: `[5, 3]`, average = `8 / 2 = 4`.
- Average difference = `|4 - 4| = 0`.

This is the minimum difference, so the answer is index `3`.

---

## Example 2

**Input:**
```
nums = [0]
```

**Output:**
```
0
```

**Explanation:** The left average is `0` and the right side is empty, so its average is also `0`.

---

## Key Learning

Prefix sums help avoid repeated subarray calculations. By maintaining the left sum and using the total sum to derive the right sum, we can solve this problem in a single traversal after the initial sum calculation.

---

## Complexity Analysis

Let `n` be the length of the array.

- **Time Complexity:** `O(n)` — one traversal to calculate the total sum and one traversal to evaluate every index.
- **Space Complexity:** `O(1)` — only a fixed number of variables are used.

---

## Language

Java
