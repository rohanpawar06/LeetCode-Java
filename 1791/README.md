# 1791. Find Center of Star Graph

**Difficulty:** Easy

**LeetCode Link:** https://leetcode.com/problems/find-center-of-star-graph/

**Topics:** Graph, Array

## Problem Statement

You are given an undirected star graph with `n` nodes numbered from `1` to `n`. A star graph has one center node that is connected to every other node. Return the center node.

## Intuition

The center node appears in every edge of a star graph. Therefore, it must be common to the first two edges. We only need to compare those two edges to find it.

## Approach

1. Compare the first node of the first edge with both nodes of the second edge.
2. If it matches either one, return it as the center.
3. Otherwise, return the second node of the first edge.

## Algorithm

- Check whether `edges[0][0]` equals `edges[1][0]` or `edges[1][1]`.
- If yes, return `edges[0][0]`.
- Otherwise, return `edges[0][1]`.

## Example

**Input:**
```java
edges = [[1,2],[2,3],[4,2]]
```

**Output:**
```java
2
```

**Explanation:** Node `2` is common to the first two edges and is connected to every other node, so it is the center.

## Key Learning

In a star graph, the center node is present in every edge. Checking the first two edges is enough to identify it.

## Complexity Analysis

- **Time Complexity:** `O(1)` — Only the first two edges are checked.
- **Space Complexity:** `O(1)` — No additional data structure is used.

## Language

Java
