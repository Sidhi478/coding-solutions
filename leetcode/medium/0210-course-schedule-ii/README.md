# Course Schedule II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

There are a total of `numCourses` courses you have to take, labeled from `0` to `numCourses - 1`. You are given an array `prerequisites` where `prerequisites[i] = [ai, bi]` indicates that you  **must**  take course `bi` first if you want to take course `ai`.

- For example, the pair [0, 1], indicates that to take course 0 you have to first take course 1.

Return  *the ordering of courses you should take to finish all courses*. If there are many valid answers, return  **any**  of them. If it is impossible to finish all courses, return  **an empty array**.

 

Original
Java
 **Example 1:** 

```
Input: numCourses = 2, prerequisites = [[1,0]]
Output: [0,1]
Explanation: There are a total of 2 courses to take. To take course 1 you should have finished course 0. So the correct course order is [0,1].

```

 **Example 2:** 

```
Input: numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
Output: [0,2,1,3]
Explanation: There are a total of 4 courses to take. To take course 3 you should have finished both courses 1 and 2. Both courses 1 and 2 should be taken after you finished course 0.
So one correct course order is [0,1,2,3]. Another correct ordering is [0,2,1,3].

```

 **Example 3:** 

```
Input: numCourses = 1, prerequisites = []
Output: [0]

```

 

 **Constraints:** 

- 1 <= numCourses <= 2000
- 0 <= prerequisites.length <= numCourses * (numCourses - 1)
- prerequisites[i].length == 2
- 0 <= ai, bi < numCourses
- ai != bi
- All the pairs [ai, bi] are distinct.

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 50.81%)  
**Memory:** 46 MB (beats 91.53%)  
**Submitted:** 2026-12-07T10:38:09.632Z  

```java
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for (int[] p : prerequisites) {
            int a = p[0];
            int b = p[1];
            graph.get(b).add(a);
            indegree[a]++;
        }
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        int ans[] = new int[numCourses];
        int idx = 0;
        while (!q.isEmpty()) {
            int curr = q.remove();
            ans[idx++] = curr;

            for (int neighbour : graph.get(curr)) {
                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }
        if (idx == numCourses) {
            return ans;
        }
        return new int[0];
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/course-schedule-ii/)