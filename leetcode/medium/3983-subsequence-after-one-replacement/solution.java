
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int i = 0;
        int j = 0;

        // Match from left
        while (i < n && j < m) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }

        if (i == n) {
            return true;
        }

        // Match from right
        int x = n - 1;
        int y = m - 1;

        while (x >= 0 && y >= 0) {
            if (s.charAt(x) == t.charAt(y)) {
                x--;
            }
            y--;
        }

        return x == 0;
    }
}
