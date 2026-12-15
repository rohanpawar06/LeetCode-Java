# 1992. Find All Groups of Farmland

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/find-all-groups-of-farmland/
- **Tags:** Array, Matrix

## Problem Statement

You are given an `m × n` binary matrix called `land`. A value of `1` represents farmland, and `0` represents forest.

Farmland groups are rectangular, and no two groups are adjacent. Find every group and return its top-left and bottom-right coordinates as `[topRow, leftColumn, bottomRow, rightColumn]`.

## Intuition

Because every farmland group is a rectangle and groups are not adjacent, the top-left cell of each group can be identified during a matrix traversal.

A cell is the top-left corner if it is `1`, and the cell above it and the cell to its left are either outside the matrix or `0`.

Once the top-left corner is found, move down to find the bottom row and right to find the rightmost column.

## Approach

1. Traverse every cell in the matrix.
2. Check whether the current cell is a top-left corner of a farmland group.
3. If it is, move downward in the same column while cells contain `1` to find the bottom row.
4. Move rightward in the same row while cells contain `1` to find the right column.
5. Store the four coordinates in the result list.
6. Convert the list into a 2D array and return it.

## Algorithm

A cell `(i, j)` is the top-left corner when:
- `land[i][j] == 1`
- `i == 0` or `land[i - 1][j] == 0`
- `j == 0` or `land[i][j - 1] == 0`

For each such cell, determine the bottom and right boundaries and add `[i, j, bottom, right]` to the answer.

## Java Solution

```java
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1
                    && (i == 0 || land[i - 1][j] == 0)
                    && (j == 0 || land[i][j - 1] == 0)) {

                    int bottom = i;
                    int right = j;

                    while (bottom + 1 < m && land[bottom + 1][j] == 1) {
                        bottom++;
                    }

                    while (right + 1 < n && land[i][right + 1] == 1) {
                        right++;
                    }

                    result.add(new int[]{i, j, bottom, right});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
```

## Example

**Input:**
```text
land = [[1,0,0],[0,1,1],[0,1,1]]
```

**Output:**
```text
[[0,0,0,0],[1,1,2,2]]
```

**Explanation:** The first farmland group contains only cell `(0,0)`. The second group is a rectangle whose top-left corner is `(1,1)` and bottom-right corner is `(2,2)`.

## Key Learning

When a matrix contains non-adjacent rectangular regions, checking the top and left neighbors can identify each rectangle's top-left corner. Its other two boundaries can then be found by scanning down and right.

## Complexity Analysis

- **Time Complexity:** `O(m × n)` — each cell is examined during the matrix traversal, and the boundary scans cover farmland cells belonging to their respective groups.
- **Auxiliary Space:** `O(1)`, excluding the result list.
- **Output Space:** `O(k)`, where `k` is the number of farmland groups.
- **Language:** Java
