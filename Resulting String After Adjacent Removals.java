class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                int diff = Math.abs(top - c);
                // Consecutive in the alphabet (diff == 1) or circular wraparound 'a'/'z' (diff == 25)
                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }
            stack.append(c);
        }

        return stack.toString();
    }
}
