# Path With Minimum Effort

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are a hiker preparing for an upcoming hike. You are given `heights`, a 2D array of size `rows x columns`, where `heights[row][col]` represents the height of cell `(row, col)`. You are situated in the top-left cell, `(0, 0)`, and you hope to travel to the bottom-right cell, `(rows-1, columns-1)` (i.e.,  **0-indexed**). You can move  **up**,  **down**,  **left**, or  **right**, and you wish to find a route that requires the minimum  **effort**.

A route's  **effort**  is the  **maximum absolute difference**  in heights between two consecutive cells of the route.

Return  *the minimum  **effort**  required to travel from the top-left cell to the bottom-right cell.* 

 

Original
Java
 **Example 1:** 

```
Input: heights = [[1,2,2],[3,8,2],[5,3,5]]
Output: 2
Explanation: The route of [1,3,5,3,5] has a maximum absolute difference of 2 in consecutive cells.
This is better than the route of [1,2,2,2,5], where the maximum absolute difference is 3.

```

 **Example 2:** 

```
Input: heights = [[1,2,3],[3,8,4],[5,3,5]]
Output: 1
Explanation: The route of [1,2,3,4,5] has a maximum absolute difference of 1 in consecutive cells, which is better than route [1,3,5,3,5].

```

 **Example 3:** 

```
Input: heights = [[1,2,1,1,1],[1,2,1,2,1],[1,2,1,2,1],[1,2,1,2,1],[1,1,1,2,1]]
Output: 0
Explanation: This route does not require any effort.

```

 

 **Constraints:** 

- rows == heights.length
- columns == heights[i].length
- 1 <= rows, columns <= 100
- 1 <= heights[i][j] <= 106

## Solution

**Language:** Java  
**Runtime:** 44 ms (beats 54.73%)  
**Memory:** 47.3 MB (beats 72.03%)  
**Submitted:** 2026-12-08T18:07:48.107Z  

```java

class Solution {
    static class Pair implements Comparable<Pair> {
        int row;
        int col;
        int effort;

        public Pair(int row, int col, int effort) {
            this.row = row;
            this.col = col;
            this.effort = effort;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.effort - p2.effort;
        }
    }

    public int minimumEffortPath(int[][] heights) {

        int n = heights.length;
        int m = heights[0].length;

        int dist[][] = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                dist[i][j] = Integer.MAX_VALUE;
            }
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        dist[0][0] = 0;
        pq.add(new Pair(0, 0, 0));

        int dr[] = {-1, 1, 0, 0};
        int dc[] = {0, 0, -1, 1};

        while (!pq.isEmpty()) {

            Pair curr = pq.remove();

            int row = curr.row;
            int col = curr.col;
            int effort = curr.effort;

            if (row == n - 1 && col == m - 1) {
                return effort;
            }

            if (effort > dist[row][col]) {
                continue;
            }

            for (int i = 0; i < 4; i++) {

                int nr = row + dr[i];
                int nc = col + dc[i];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m) {

                    int wt = Math.abs(heights[row][col] -
                                      heights[nr][nc]);

                    int newEffort = Math.max(effort, wt);

                    if (newEffort < dist[nr][nc]) {

                        dist[nr][nc] = newEffort;

                        pq.add(new Pair(nr, nc, newEffort));
                    }
                }
            }
        }

        return 0;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/path-with-minimum-effort/)