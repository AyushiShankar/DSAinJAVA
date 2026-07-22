package Arrays;

import java.util.Stack;

public class validParanthesis {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack();
        int right = 0;
        while(right < s.length()) {
            char str = s.charAt(right);
            switch(str){
                case '(':
                stack.push(str);
                break;
                case '{':
                stack.push(str);
                break;
                case '[':
                stack.push(str);
                break;
                default:
                if (stack.isEmpty()) return false;
                if (str == ']'&& stack.pop() != '[')
                    return false;
                else if (str == '}'&& stack.pop() != '{')
                    return false;    
                else if (str == ')'&& stack.pop() != '(')
                    return false; 
                

            }
right++;

        }

return stack.isEmpty();
        
    }
}