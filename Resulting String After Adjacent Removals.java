class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                int diff = Math.abs(top - c);
