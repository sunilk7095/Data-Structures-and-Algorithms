import java.util.*;

class Solution {
    public String decodeString(String s) {

        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();

        StringBuilder currentString = new StringBuilder();
        int number = 0;

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {
                number = number * 10 + (ch - '0');
            }

            else if (ch == '[') {
                countStack.push(number);
                stringStack.push(currentString);

                currentString = new StringBuilder();
                number = 0;
            }

            else if (ch == ']') {
                int repeat = countStack.pop();
                StringBuilder previousString = stringStack.pop();

                for (int i = 0; i < repeat; i++) {
                    previousString.append(currentString);
                }

                currentString = previousString;
            }

            else {
                currentString.append(ch);
            }
        }

        return currentString.toString();
    }
}