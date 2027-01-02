# 1796. Second Largest Digit in a String

**Difficulty:** Easy

**LeetCode:** https://leetcode.com/problems/second-largest-digit-in-a-string/

**Tags:** String, Traversal

## Problem Statement

Given a string containing lowercase English letters and digits, return the second-largest unique digit in the string. If the second-largest digit does not exist, return -1.

## Intuition

We only need to keep track of the two largest distinct digits while traversing the string once.

## Approach

1. Initialize `largest` and `secondLargest` to -1.
2. Traverse each character in the string.
3. If the character is a digit, convert it into an integer.
4. If the digit is greater than `largest`, move the current largest digit into `secondLargest` and update `largest`.
5. Otherwise, if the digit is smaller than `largest` but greater than `secondLargest`, update `secondLargest`.
6. Return `secondLargest`.

Duplicate digits are ignored because a digit equal to `largest` cannot become the second-largest distinct digit.

## Example

**Input:** `s = "dfa12321afd"`

**Output:** `2`

**Explanation:** The unique digits are 1, 2, and 3. The largest is 3, so the second-largest is 2.

## Key Learning

Use two variables to find the two largest distinct values in a single traversal.

## Algorithm

Single-pass traversal with two variables.

## Time Complexity

**O(n)** — Each character is visited once, where n is the length of the string.

## Space Complexity

**O(1)** — Only two variables are used.

## Language

Java
