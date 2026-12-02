# 1202. Smallest String With Swaps

**Difficulty:** Medium  
**LeetCode:** [1202. Smallest String With Swaps](https://leetcode.com/problems/smallest-string-with-swaps/)  
**Topics:** String, Union Find, Sorting, Priority Queue

---

## Problem Statement

You are given a string `s` and a list of index pairs. For every pair `[a, b]`, you are allowed to swap the characters at indices `a` and `b), any number of times.

Return the lexicographically smallest string that can be obtained after performing the allowed swaps.

---

## Intuition

Some positions can be connected through a chain of allowed swaps. All positions in the same connected component can exchange their characters with one another.

To obtain the smallest possible string:

- Group indices that belong to the same connected component using Disjoint Set Union (DSU).
- Collect all characters belonging to each component.
- Sort the characters in ascending order.
- Place the smallest available character at the earliest index in that component.

A min-heap helps retrieve the smallest character efficiently.

---

## Approach

1. Initialize a DSU parent array so every index is initially its own component.
2. For every pair, union the two indices.
3. Traverse the string and find the root component of each index.
4. Store each character in a min-heap associated with its component root.
5. Traverse the indices again. For each index, remove the smallest character from its component's heap and append it to the result.
6. Return the constructed string.

---

## Java Solution

```java
import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(parent, pair.get(0), pair.get(1));
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            map.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            result.append(map.get(root).poll());
        }

        return result.toString();
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);

        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }
}
```

---

## Example

**Input:**
```
s = "dcab"
pairs = [[0,3],[1,2]]
```

**Output:**
```
"bacd"
```

**Explanation:**

- Indices 0 and 3 form one component. Their characters are `d` and `b`; sorted order is `b, d`.
- Indices 1 and 2 form another component. Their characters are `c` and `a`; sorted order is `a, c`.
- Place the sorted characters back into their corresponding indices to get `"bacd"`.

---

## Key Learning

DSU identifies groups of positions that can exchange values through a sequence of allowed swaps. Sorting values within each connected component and assigning them to indices in ascending order gives the lexicographically smallest result.

---

## Complexity Analysis

Let `n` be the length of the string and `m` be the number of swap pairs.

- **Time Complexity:** `O((n + m) × α(n) + n log n)`. DSU operations take nearly constant amortized time, and sorting all component characters using priority queues takes at most `O(n log n)).
- **Space Complexity:** `O(n)` for the parent array, component heaps, and result string.

---

## Language

Java
