//Write a stack client Parentheses.java that reads a string of parentheses, square brackets,
//and curly braces from standard input and uses a stack to determine whether they are properly balanced.
//For example, your program should print true for [()]{}{[()()]()} and false for [(]).
import java.util.*;
public class Parentheses {
    public static void main(String[] args) {
        String s = args[0];

    }
    public static boolean counter(String s){
        Stack<Character> stack = new Stack<Character>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == '{' || c == '(' || c == '[') {
                stack.push(c);
            }
            else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                        (c == ']' && top != '[') ||
                        (c == '}' && top != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();

    }
}
