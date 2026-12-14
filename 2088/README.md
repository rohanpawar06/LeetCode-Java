# 2088. Count Fertile Pyramids in a Land

- **Difficulty:** Medium
- **LeetCode:** https://leetcode.com/problems/count-fertile-pyramids-in-a-land/
- **Tags:** Array, Dynamic Programming, Matrix

## Problem Statement

You are given a binary matrix `grid`. A pyramid is a group of fertile cells (`1`) arranged in a triangular shape:

- A downward pyramid has one cell at the top, with each lower row containing one more cell on both sides.
- An upward (inverted) pyramid has the same shape flipped vertically.

A pyramid must have a height of at least 2. Return the total number of downward and upward pyramids in the grid.

## Intuition

For every fertile cell, consider it as the apex of a pyramid.

A pyramid can grow one level only when the three cells directly below its current base (left, center, and right) can each support a pyramid of the required height. Dynamic programming lets us calculate the maximum possible height from those three neighboring cells.

We perform this calculation twice:
1. From bottom to top to count downward pyramids.
2. From top to bottom to count upward pyramids.

## Approach

Use a 2D DP array where `dp[i][j]` represents the number of additional levels that can be added below (or above, in the second pass) a fertile cell at `(i, j)`.

For each pass:
- A barren cell (`0`) is assigned `-1`.
- A fertile cell on the relevant boundary is assigned `0`, because it cannot form a pyramid of height 2 in that direction.
- Every other fertile cell gets `1 + min(leftDiagonal, sameColumn, rightDiagonal)`.

The DP value is exactly the number of valid pyramids with that cell as the apex, so add it to the answer.

## Algorithm

1. Initialize a DP matrix and an answer variable.
2. Traverse the grid from bottom to top to count downward pyramids.
3. For each fertile interior cell, calculate its DP value using the three cells in the next row.
4. Traverse the grid from top to bottom to count upward pyramids.
5. For each fertile interior cell, calculate its DP value using the three cells in the previous row.
6. Return the accumulated answer.

## Java Solution

```java
class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int answer = 0;

        // Count downward pyramids.
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    dp[i][j] = -1;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j - 1],
                        Math.min(dp[i + 1][j], dp[i + 1][j + 1])
                    );
                    answer += dp[i][j];
                }
            }
        }

        // Count upward (inverted) pyramids.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    dp[i][j] = -1;
                } else if (i == 0 || j == 0 || j == n - 1) {
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j - 1],
                        Math.min(dp[i - 1][j], dp[i - 1][j + 1])
                    );
                    answer += dp[i][j];
                }
            }
        }

        return answer;
    }
}
```

## Example

**Input:**
```text
grid = [[0,1,1,0],[1,1,1,1]]
```

**Output:**
```text
2
```

**Explanation:** There are two valid pyramids of height 2: one downward and one upward.

## Key Learning

For pyramid-shaped patterns in a matrix, the minimum of three neighboring DP states determines whether the current cell can support another level. Assigning `-1` to barren cells and `0` to fertile boundary cells is important to keep the recurrence correct.

## Complexity Analysis

- **Time Complexity:** `O(m × n)` — the grid is traversed twice.
- **Space Complexity:** `O(m × n)` — the DP matrix.
- **Language:** Java
