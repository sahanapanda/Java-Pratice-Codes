class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) {
            return false;
        }

        int a = 0; // matched length of s with 0 replacements
        int b = 0; // matched length of s with at most 1 replacement

        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);

            // Either extend b on a natural match, or advance from a using 1 replacement
            int nextB = (b < n && ch == s.charAt(b)) ? b + 1 : b;
            b = Math.max(a + 1, nextB);

            // Extend a only on a natural match
            if (a < n && ch == s.charAt(a)) {
                a++;
            }
        }

        return b >= n;
    }
}
