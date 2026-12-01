# 1201. Ugly Number III

**Difficulty:** Medium  
**LeetCode:** [1201. Ugly Number III](https://leetcode.com/problems/ugly-number-iii/)  
**Topics:** Math, Binary Search, Number Theory

---

## Problem Statement

An ugly number is a positive integer that is divisible by at least one of the given integers `a`, `b`, or `c`.

Given four integers `n`, `a`, `b`, and `c`, return the `n`-th ugly number.

---

## Intuition

Checking every number one by one would be too slow because the answer can be very large.

Instead, use **Binary Search on Answer**. For a chosen number `mid`, count how many positive integers from `1` to `mid` are divisible by `a`, `b`, or `c`.

If this count is at least `n`, the answer is at or before `mid`. Otherwise, the answer must be greater than `mid`.

To avoid counting numbers more than once, use the **Inclusion-Exclusion Principle**.

---

## Approach

1. Calculate the LCM of every pair: `lcm(a,b)`, `lcm(a,c)`, and `lcm(b,c)).
2. Calculate `lcm(a,b,c)) using `lcm(lcm(a,b),c)`.
3. Binary search between `1` and `2,000,000,000`.
4. For each middle value, count the numbers divisible by at least one of `a`, `b`, or `c`:

   ```
   count = mid/a + mid/b + mid/c
         - mid/lcm(a,b)
         - mid/lcm(a,c)
         - mid/lcm(b,c)
         + mid/lcm(a,b,c)
   ```

5. If `count >= n`, move the right boundary to `mid`.
6. Otherwise, move the left boundary to `mid + 1`.
7. When both boundaries become equal, that value is the answer.

**Overflow handling:** An LCM larger than the maximum possible answer contributes zero to the count. The implementation caps such LCM values at `2,000,000,001`, preventing long overflow while preserving the counting result.

---

## Java Solution

```java
class Solution {
    private static final long LIMIT = 2_000_000_000L;

    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        long left = 1;
        long right = LIMIT;

        while (left < right) {
            long mid = left + (right - left) / 2;

            long count = mid / a + mid / b + mid / c
                    - mid / ab - mid / ac - mid / bc
                    + mid / abc;

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        if (a > LIMIT || b > LIMIT) {
            return LIMIT + 1;
        }

        long value = a / gcd(a, b);

        if (value > LIMIT / b) {
            return LIMIT + 1;
        }

        return value * b;
    }
}
```

---

## Example

**Input:**
```
n = 3, a = 2, b = 3, c = 5
```

The ugly numbers in increasing order are:

```
2, 3, 4, 5, 6, 8, ...
```

The third ugly number is `4`.

**Output:**
```
4
```

---

## Key Learning

- Binary Search on Answer helps find the smallest value satisfying a condition.
- Inclusion-Exclusion counts values belonging to multiple sets without duplicates.
- LCM helps count numbers divisible by multiple divisors.
- Use `long` and safe LCM calculations to avoid integer overflow.

---

## Complexity Analysis

Let `U = 2,000,000,000`.

- **Time Complexity:** `O(log U + log(max(a,b,c)))). Binary search performs `O(log U)` iterations, each with constant-time counting. GCD/LCM calculations take logarithmic time.
- **Space Complexity:** `O(1)`, because only a fixed number of variables are used.

---

## Language

Java
