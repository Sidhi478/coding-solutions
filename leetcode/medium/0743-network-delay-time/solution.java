
import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        // 1. Create adjacency list
        List<int[]>[] graph = new ArrayList[n + 1];

        for (int i = 0; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        // 2. Store edges
        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            graph[u].add(new int[]{v, w});
        }

        // 3. Initialize distance array
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0;

        // 4. Create PriorityQueue
        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        pq.offer(new int[]{k, 0});

        // 5. Apply Dijkstra
        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int node = curr[0];
            int time = curr[1];

            if (time > dist[node]) {
                continue;
            }

            for (int[] neighbor : graph[node]) {

                int nextNode = neighbor[0];
                int weight = neighbor[1];

                int newDist = time + weight;

                if (newDist < dist[nextNode]) {

                    dist[nextNode] = newDist;

                    pq.offer(new int[]{nextNode, newDist});
                }
            }
        }

        // 6. Find maximum shortest distance
        int ans = 0;

        for (int i = 1; i <= n; i++) {

            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}
