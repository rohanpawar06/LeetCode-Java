# 1203. Sort Items by Groups Respecting Dependencies

**Difficulty:** Hard  
**LeetCode:** [1203. Sort Items by Groups Respecting Dependencies](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/)  
**Topics:** Graph, Topological Sort, Breadth-First Search

---

## Problem Statement

You are given `n` items, `m` groups, a group assignment for every item, and a list of dependencies.

An item may belong to no group, represented by `-1`. Each item in `beforeItems[i]` must appear before item `i`.

Return an ordering of all items such that:
- Every dependency is respected.
- Items belonging to the same group appear consecutively.

If no valid ordering exists, return an empty array.

---

## Intuition

A normal topological sort can satisfy all item dependencies, but it may place items from different groups between items of the same group.

To solve both requirements, we perform **two topological sorts**:

1. A group-level topological sort to determine the order of groups.
2. An item-level topological sort to determine the dependency order of individual items.

After that, we collect the items of each group in item-topological order and append the groups in group-topological order.

---

## Approach

1. Assign a new unique group to every item whose group is `-1`. This ensures every item belongs to a group.
2. Build two directed graphs:
   - **Item graph:** Add an edge from prerequisite item to dependent item.
   - **Group graph:** When a dependency connects two different groups, add an edge from the prerequisite's group to the dependent item's group.
3. Maintain indegree arrays for both graphs.
4. Apply Kahn's Algorithm (BFS topological sort) to the group graph.
5. Apply Kahn's Algorithm to the item graph.
6. If either sort does not include every node, a cycle exists and no valid ordering is possible. Return an empty array.
7. Traverse the item order and place each item into its corresponding group list.
8. Append the lists in group-topological order to build the final answer.

---

## Java Solution

```java
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        int[] groupIndegree = new int[totalGroups];
        int[] itemIndegree = new int[n];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[i] != group[prev]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);
        if (groupOrder.size() != totalGroups) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            groupedItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        int[] answer = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                answer[index++] = item;
            }
        }

        return answer;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}
```

---

## Example

**Input:**
```
n = 8
m = 2
group = [-1,-1,1,0,0,1,0,-1]
beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]
```

**One valid output:**
```
[6,3,4,1,5,2,0,7]
```

The output respects all prerequisites and keeps the items of each group together. Other valid orderings may also be accepted.

---

## Key Learning

- Topological sorting is used to order tasks with dependencies.
- Kahn's Algorithm uses indegrees and a queue to perform topological sorting.
- For grouped dependency problems, sorting only individual items may not keep groups consecutive.
- Building separate graphs for groups and items handles both requirements.

---

## Complexity Analysis

Let:
- `N` = number of items
- `G` = number of groups after assigning new groups
- `E` = number of dependency edges

**Time Complexity:** `O(N + G + E)`. Both topological sorts and the final grouping process visit each node and edge a constant number of times.

**Space Complexity:** `O(N + G + E)` for the two graphs, indegree arrays, queues, and grouped item lists.

---

## Language

Java
