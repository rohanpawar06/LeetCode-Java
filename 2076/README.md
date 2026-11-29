# 2076. Process Restricted Friend Requests

**Difficulty:** Hard  
**LeetCode:** [2076. Process Restricted Friend Requests](https://leetcode.com/problems/process-restricted-friend-requests/)  
**Topics:** Array, Hash Table, Disjoint Set Union

---

## Problem Statement

There are `n` people numbered from `0` to `n - 1`. You are given a list of restricted pairs and a list of friend requests.

A request from person `u` to person `v` can be accepted only if accepting it does not cause any restricted pair to become friends, either directly or indirectly.

Process the requests in order and return a boolean array. Each position is `true` if the corresponding request is accepted, otherwise `false`.

---

## Intuition

We use **Disjoint Set Union (DSU)**, also called Union-Find, to keep track of connected friendship groups.

Before joining two groups, we check every restricted pair. If the two people in a restricted pair would end up in the same group after the merge, the request must be rejected.

If no restriction is violated, we merge the two groups and accept the request.

---

## Approach

1. Initially, every person belongs to their own group. Set `parent[i] = i`.
2. Process each friend request in the given order.
3. Find the group representatives of both requested people.
4. If both people already have the same representative, accept the request.
5. Otherwise, check every restricted pair:
   - Find the representatives of both people in the restricted pair.
   - If those representatives match the two groups being merged, the request would violate a restriction.
6. If a restriction is violated, reject the request.
7. Otherwise, merge the two groups and accept the request.
8. Return the result array.

---

## Java Solution

```java
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(parent, u);
            int rootV = find(parent, v);

            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] restriction : restrictions) {
                int rootX = find(parent, restriction[0]);
                int rootY = find(parent, restriction[1]);

                if ((rootU == rootX && rootV == rootY) ||
                    (rootU == rootY && rootV == rootX)) {
                    valid = false;
                    break;
                }
            }

            result[i] = valid;

            if (valid) {
                parent[rootU] = rootV;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }
}
```

---

## Example

**Input:**
```
n = 3
restrictions = [[0, 1]]
requests = [[0, 2], [2, 1]]
```

**Output:**
```
[true, false]
```

**Explanation:**

- Request `[0, 2]`: Accept it because no restriction is violated. People 0 and 2 become friends.
- Request `[2, 1]`: Reject it because people 0 and 1 are restricted. Joining person 2 with person 1 would connect them indirectly.

---

## Key Learning

DSU helps efficiently track connected components. When a problem has restrictions on which groups can be merged, check the restricted pairs before performing each union operation.

---

## Complexity Analysis

Let:
- `Q` = number of friend requests
- `R` = number of restricted pairs
- `n` = number of people

**Time Complexity:** `O(n + Q × R × α(n))), where `α(n)` is the inverse Ackermann function. Each request checks the restrictions, and each `find` operation is nearly constant time with path compression.

**Space Complexity:** `O(n + Q)` including the parent array and returned result array. The auxiliary DSU space is `O(n)`.

---

## Language

Java
