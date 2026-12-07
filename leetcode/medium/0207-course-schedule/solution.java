
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        // Create graph
        for(int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        // Create directed edges
        for(int[] p : prerequisites) {
            int a = p[0];
            int b = p[1];

            graph.get(b).add(a);
        }

        // Calculate indegree
        int[] indegree = new int[numCourses];

        for(int i = 0; i < numCourses; i++) {
            for(int neighbor : graph.get(i)) {
                indegree[neighbor]++;
            }
        }

        // Add courses with indegree 0
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < numCourses; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        int count = 0;

        // BFS
        while(!q.isEmpty()) {

            int curr = q.remove();
            count++;

            for(int neighbor : graph.get(curr)) {

                indegree[neighbor]--;

                if(indegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        }

        return count == numCourses;
    }
}
