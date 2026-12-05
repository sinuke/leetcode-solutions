package com.sinuke.medium;

import java.util.Stack;

public class ResultingStringAfterAdjacentRemovals {

    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        var sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            if (!stack.isEmpty()) {
                char c2 = stack.peek();
                if ((Math.abs(c1 - c2) == 1) || (c1 == 'a' && c2 == 'z') || (c1 == 'z' && c2 == 'a')) {
                    stack.pop();
                    sb.setLength(sb.length() - 1);
                } else {
                    stack.push(c1);
                    sb.append(c1);
                }
            } else {
                stack.push(c1);
                sb.append(c1);
            }
        }

        return sb.toString();
    }

}
