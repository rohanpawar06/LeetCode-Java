# 2097. Valid Arrangement of Pairs

**Difficulty:** Hard  
**LeetCode:** [2097. Valid Arrangement of Pairs](https://leetcode.com/problems/valid-arrangement-of-pairs/)  
**Topics:** Graph, Eulerian Path, Hierholzer's Algorithm, Hash Table

---

## Problem Statement

You are given a 2D integer array `pairs`, where each pair `[u, v]` represents a directed edge from `u` to `v`.

Arrange all pairs so that the second number of each pair is equal to the first number of the next pair. Every pair must be used exactly once.

Return any valid arrangement.

---

## Intuition

This is a **Directed Eulerian Path** problem. We need to use every directed edge exactly once.

We can solve it using **Hierholzer's Algorithm**:

- Build a directed graph from the pairs.
- Find the correct starting node using indegree and outdegree.
- Traverse and remove edges as they are used.
- Add a node to the path only after all its outgoing edges have been processed.
- Reverse the resulting path to get the final arrangement.

An iterative stack is used instead of recursive DFS to avoid stack overflow for large inputs.

---

## Approach

1. Build an adjacency list using a HashMap. Each pair `[u, v]` creates an edge from `u` to `v`.
2. Calculate the indegree and outdegree of every node.
3. Find the starting node:
   - If a node has `outdegree - indegree = 1`, start from that node.
   - Otherwise, start from the first pair's starting value.
4. Push the starting node into a stack.
5. While the stack is not empty:
   - If the top node has an unused outgoing edge, remove that edge and push its destination.
   - Otherwise, pop the node and add it to the path.
6. Reverse the path.
7. Convert every two consecutive nodes into an answer pair.

---

## Java Solution

```java
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : out.keySet()) {
            if (out.get(node) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();
            Deque<Integer> neighbors = graph.get(node);

            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.removeLast());
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}
```

---

## Example

**Input:**
```
pairs = [[5,1],[4,5],[11,9],[9,4]]
```

**One valid output:**
```
[[11,9],[9,4],[4,5],[5,1]]
```

**Explanation:**

- `11 -> 9`
- `9 -> 4`
- `4 -> 5`
- `5 -> 1`

Every pair is used exactly once, and the end of each pair matches the start of the next pair.

---

## Key Learning

- A problem that asks to use every directed edge exactly once is often an Eulerian Path problem.
- Hierholzer's Algorithm finds an Eulerian path in linear time.
- Indegree and outdegree help identify the starting node.
- An iterative stack avoids recursion-depth problems.

---

## Complexity Analysis

Let `E` be the number of pairs.

- **Time Complexity:** `O(E)`. Every edge is inserted, removed, and processed exactly once. Reversing the path also takes linear time.
- **Space Complexity:** `O(E)` for the graph, stack, and resulting path.

---

## Language

Java
