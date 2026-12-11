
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
