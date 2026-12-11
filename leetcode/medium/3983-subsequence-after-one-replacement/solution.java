
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int i = 0;
        int j = 0;
        int mismatch = 0;

        while (i < n && j < m) {

            if (s.charAt(i) == t.charAt(j)) {
                i++;
                j++;
            } 
            else {
                mismatch++;

                if (mismatch > 1) {
                    j++;
                } else {
                    i++;
                    j++;
                }
            }
        }

        return i == n;
    }
}
