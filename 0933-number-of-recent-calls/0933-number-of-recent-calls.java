
import java.util.*;

class RecentCounter {

    Queue<Integer> q;

    public RecentCounter() {
        q = new LinkedList<>();
    }

    public int ping(int t) {

        // Add current request
        q.offer(t);

        // Remove requests outside the 3000 ms range
        while (q.peek() < t - 3000) {
            q.poll();
        }

        // Return number of recent requests
        return q.size();
    }
}
