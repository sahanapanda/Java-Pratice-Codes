import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        // Map each character `old` to the set of allowed replacement characters `new`
        Map<Character, Set<Character>> allowed = new HashMap<>();
        for (char[] pair : mappings) {
            allowed.computeIfAbsent(pair[0], k -> new HashSet<>()).add(pair[1]);
        }

        // Check every window of length `m` in `s`
        for (int i = 0; i <= n - m; i++) {
            boolean isMatch = true;
            for (int j = 0; j < m; j++) {
                char targetChar = s.charAt(i + j);
                char subChar = sub.charAt(j);

                if (targetChar == subChar) {
                    continue;
                }

                Set<Character> replacements = allowed.get(subChar);
                if (replacements == null || !replacements.contains(targetChar)) {
                    isMatch = false;
                    break;
                }
            }
            if (isMatch) {
                return true;
            }
        }

        return false;
    }
}
