# Longest Common Prefix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string `""`.

 

Original
Java
 **Example 1:** 

```
Input: strs = ["flower","flow","flight"]
Output: "fl"

```

 **Example 2:** 

```
Input: strs = ["dog","racecar","car"]
Output: ""
Explanation: There is no common prefix among the input strings.

```

 

 **Constraints:** 

- 1 <= strs.length <= 200
- 0 <= strs[i].length <= 200
- strs[i] consists of only lowercase English letters if it is non-empty.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 61.11%)  
**Memory:** 42.5 MB (beats 88.54%)  
**Submitted:** 2026-12-11T18:27:21.166Z  

```java
class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder ans = new StringBuilder();
        for(int i=0;i<strs[0].length();i++){
            char ch = strs[0].charAt(i);

            for(int j=0;j<strs.length;j++){
                if(i>=strs[j].length()||strs[j].charAt(i)!=ch){
                    return ans.toString();

                }

            }
            ans.append(ch);
        }
        return ans.toString();
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-common-prefix/)