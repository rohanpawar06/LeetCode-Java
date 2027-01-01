# 278. First Bad Version

**Difficulty:** Easy

**LeetCode Link:** https://leetcode.com/problems/first-bad-version/

**Topics:** Binary Search

## Problem Statement

You are given `n) versions of a product. Once a version is bad, every version after it is also bad. Find the first bad version using the provided `isBadVersion(version)` API.

## Intuition

The versions follow a sorted pattern: good, good, good, bad, bad. Binary Search can find the first bad version without checking every version one by one.

## Approach

1. Set the search range from version `1` to `n`.
2. Find the middle version.
3. If the middle version is bad, the first bad version is at the middle or before it. Move the right boundary to `mid`.
4. If the middle version is good, search after it by moving the left boundary to `mid + 1`.
5. When both boundaries become equal, that version is the first bad version.

## Algorithm

- Initialize `left = 1` and `right = n`.
- While `left < right`, calculate `mid = left + (right - left) / 2`.
- Use `isBadVersion(mid)` to decide which half to search.
- Return `left`.

## Example

**Input:**
```text
n = 5
first bad version = 4
```

**Versions:**
```text
1    2    3    4    5
Good Good Good Bad  Bad
```

**Output:**
```text
4
```

## Key Learning

When values follow a pattern like `Good Good Bad Bad`, Binary Search can efficiently find the first bad value.

## Complexity Analysis

- **Time Complexity:** `O(log n)` — The search range is halved in each iteration.
- **Space Complexity:** `O(1)` — Only a few variables are used.

## Language

Java
