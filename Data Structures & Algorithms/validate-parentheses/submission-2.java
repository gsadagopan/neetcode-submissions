class Solution {
    public boolean isValid(String s) { // Stack to keep track of open brackets waiting to be closed
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // 1. Opening brackets get pushed onto the top of the stack
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            // 2. Closing brackets must match the most recent (top) opening bracket
            else {
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();
                if (ch == ')' && top != '(')
                    return false;
                if (ch == '}' && top != '{')
                    return false;
                if (ch == ']' && top != '[')
                    return false;
            }
        }

        // Valid only if no unclosed opening brackets remain
        return stack.isEmpty();
    }
}
