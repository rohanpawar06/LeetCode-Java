# 3732. Maximum Product of Three Elements After One Replacement

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
- **Topics:** Array, Greedy, Math

## Problem Statement

You are given an integer array `nums`.

You must replace exactly one element in the array with any integer value in the range `[-10^5, 10^5]` (inclusive).

After performing this replacement, determine the maximum possible product of any three elements at distinct indices.

Return the maximum product achievable.

## Intuition

The replacement value can have an absolute value of `100000`. Therefore, the best result is obtained by choosing the two existing elements with the largest absolute values and using the replacement as the third element.

The sign of the replacement can be chosen freely:

- If the product of the selected pair is positive, replace another element with `100000`.
- If the product is negative, replace another element with `-100000`.
- If the product is zero, the resulting product is zero.

Since the array contains at least three elements, there is always a third index that can be replaced after choosing the two indices.

Thus, the answer is:

`100000 * (largest absolute value) * (second largest absolute value)`

## Approach: Greedy

We do not need to sort the array. We can find the two largest absolute values in one traversal.

Maintain two variables:

- `max1`: largest absolute value found so far.
- `max2`: second-largest absolute value found so far.

For every element:

1. Convert it to a `long` before applying `Math.abs`.
2. If its absolute value is greater than `max1`, move `max1` to `max2` and update `max1`.
3. Otherwise, if it is greater than `max2`, update `max2`.
4. Return `max1 * max2 * 100000L`.

## Java Solution

```java
class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {
            long value = Math.abs((long) num);

            if (value > max1) {
                max2 = max1;
                max1 = value;
            } else if (value > max2) {
                max2 = value;
            }
        }

        return max1 * max2 * 100000L;
    }
}
```

## Example Walkthrough

**Input:**
```text
nums = [-5, 7, 0]
```

The two largest absolute values are:

- `|-5| = 5`
- `|7| = 7`

Their product is `-35`. Replace `0` with `-100000` to make the final product positive:

`(-5) * 7 * (-100000) = 3500000`

**Output:**
```text
3500000
```

## Key Learning

When a problem allows choosing a replacement value from a symmetric range around zero, consider whether its sign can be selected to make the product positive. For this problem, only the two largest absolute values in the original array matter.

## Complexity Analysis

- **Time Complexity:** `O(n)` — one traversal of the array.
- **Space Complexity:** `O(1)` — only two variables are used.

## Language

Java
