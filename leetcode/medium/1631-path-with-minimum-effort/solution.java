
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
