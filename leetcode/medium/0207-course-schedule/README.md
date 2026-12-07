# Course Schedule

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

There are a total of `numCourses` courses you have to take, labeled from `0` to `numCourses - 1`. You are given an array `prerequisites` where `prerequisites[i] = [ai, bi]` indicates that you  **must**  take course `bi` first if you want to take course `ai`.

- For example, the pair [0, 1], indicates that to take course 0 you have to first take course 1.

Return `true` if you can finish all courses. Otherwise, return `false`.

 

Original
Java
 **Example 1:** 

```
Input: numCourses = 2, prerequisites = [[1,0]]
Output: true
Explanation: There are a total of 2 courses to take. 
To take course 1 you should have finished course 0. So it is possible.

```

 **Example 2:** 

```
Input: numCourses = 2, prerequisites = [[1,0],[0,1]]
Output: false
Explanation: There are a total of 2 courses to take. 
To take course 1 you should have finished course 0, and to take course 0 you should also have finished course 1. So it is impossible.

```

 

 **Constraints:** 

- 1 <= numCourses <= 2000
- 0 <= prerequisites.length <= 5000
- prerequisites[i].length == 2
- 0 <= ai, bi < numCourses
- All the pairs prerequisites[i] are unique.

## Solution

**Language:** Java  
**Runtime:** 8 ms (beats 31.92%)  
**Memory:** 46.9 MB (beats 32.71%)  
**Submitted:** 2026-12-07T11:46:04.361Z  

```java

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

```

---

[View on LeetCode](https://leetcode.com/problems/course-schedule/)