# 3530. Maximum Profit from Valid Topological Order in DAG

**Difficulty:** Hard

**LeetCode:** https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/

**Tags:** Graph, Dynamic Programming, Bitmask, Topological Sort

## Problem Statement

You are given a directed acyclic graph with `n` nodes, an edge list `edges`, and an array `score`. Every node must be placed in a topological ordering, so a node must appear after all nodes that have an edge directed into it.

The position of the first node is 1. The profit of an ordering is the sum of each node's score multiplied by its position. Return the maximum possible profit among all valid topological orderings.

## Intuition

A node can be selected next only after all its prerequisite nodes have already been selected. The choice of the next node affects the positions and therefore the total profit.

Use bitmask dynamic programming to represent the set of nodes already placed. Since the graph has a small number of nodes, a bitmask can represent every possible subset.

## Approach

1. Build a prerequisite bitmask for every node. Bit `j` is set in `pre[i]` when node `j` must appear before node `i`.
2. Define `dp[mask]` as the maximum profit after placing exactly the nodes represented by `mask`.
3. The next position is `Integer.bitCount(mask) + 1`.
4. For each unselected node, check whether all its prerequisites are included in `mask`.
5. If it is available, add its score multiplied by the next position and update the next state.
6. The answer is the DP value for the mask containing every node.

## Algorithm

- Initialize all DP states to `-1`, and set `dp[0] = 0`.
- For each reachable mask:
  - Calculate the next position.
  - Check every node that is not yet selected.
  - A node is available when `(mask & pre[i]) == pre[i]`.
  - Update `dp[mask | (1 << i)]` with the larger profit.
- Return `dp[(1 << n) - 1]`.

## Example

**Input:**

```text
n = 3
edges = [[0,1],[0,2]]
score = [1,6,3]
```

Node 0 must appear before nodes 1 and 2. One optimal ordering is `[0, 2, 1]`.

| Node | Position | Score | Contribution |
|---|---:|---:|---:|
| 0 | 1 | 1 | 1 |
| 2 | 2 | 3 | 6 |
| 1 | 3 | 6 | 18 |

**Output:** `25`

## Key Learning

Bitmask DP can represent subsets of processed graph nodes. A prerequisite mask makes it efficient to check whether a node is currently available, while DP explores all valid topological choices and keeps the best profit for each subset.

## Complexity

Let `n` be the number of nodes and `E` the number of edges.

- **Time Complexity:** `O(E + n * 2^n)`, including prerequisite construction and checking up to `n` possible next nodes for each subset.
- **Space Complexity:** `O(2^n + n)`, for the DP array and prerequisite masks.

## Language

Java
