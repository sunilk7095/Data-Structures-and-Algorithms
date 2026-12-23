
import java.util.Stack;

class StockSpanner {

    Stack<int[]> stack;
    int day;

    public StockSpanner() {
        stack = new Stack<>();
        day = 0;
    }

    public int next(int price) {

        while (!stack.isEmpty() &&
               stack.peek()[0] <= price) {

            stack.pop();
        }

        int span;

        if (stack.isEmpty()) {
            span = day + 1;
        } else {
            span = day - stack.peek()[1];
        }

        stack.push(new int[]{price, day});

        day++;

        return span;
    }
}
