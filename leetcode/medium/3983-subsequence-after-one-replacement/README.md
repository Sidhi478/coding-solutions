# Subsequence After One Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two strings `s` and `t` consisting of lowercase English letters.

You may choose  **at most**  one index in `s` and replace the character at that index with any lowercase English letter.

Return `true` if it is possible to make `s` a subsequence of `t`; otherwise, return `false`.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "cat", t = "chat"

 **Output:**  true

 **Explanation:** 

- Replace s[1] from 'a' to 'h'. The resulting string is "cht".
- "cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in order.

 **Example 2:** 

 **Input:**  s = "plane", t = "apple"

 **Output:**  false

 **Explanation:** 

- The characters 'p', 'l', and 'e' can be matched in t, but the remaining characters cannot be matched while preserving the required order.
- Even after replacing any one character in s, it is impossible to make s a subsequence of t.

 

 **Constraints:** 

- 1 <= s.length, t.length <= 105
- s and t consist only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 41.7 MB  
**Submitted:** 2026-12-11T07:59:38.556Z  

```java

class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int i = 0;
        int j = 0;

        while (i < n && j < m) {

            if (s.charAt(i) == t.charAt(j)) {
                i++;
                j++;
            } else {
                i++;
                j++;
                
                // Try replacing this character
                if (i == n) {
                    return true;
                }

                // Check whether remaining characters match
                int k = i;
                int l = j;

                while (k < n && l < m) {
                    if (s.charAt(k) == t.charAt(l)) {
                        k++;
                    }
                    l++;
                }

                return k == n;
            }
        }

        return i == n;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/subsequence-after-one-replacement/)