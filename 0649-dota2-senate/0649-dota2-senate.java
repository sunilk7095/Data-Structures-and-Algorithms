
import java.util.*;

class Solution {

    public String predictPartyVictory(String senate) {

        int n = senate.length();

        Queue<Integer> rQueue = new LinkedList<>();
        Queue<Integer> dQueue = new LinkedList<>();

        // Store indices of both parties
        for (int i = 0; i < n; i++) {

            if (senate.charAt(i) == 'R') {
                rQueue.offer(i);
            } 
            else {
                dQueue.offer(i);
            }
        }

        // Simulate voting
        while (!rQueue.isEmpty() && !dQueue.isEmpty()) {

            int r = rQueue.poll();
            int d = dQueue.poll();

            // Radiant gets the turn first
            if (r < d) {
                rQueue.offer(r + n);
            } 
            else {
                dQueue.offer(d + n);
            }
        }

        // Determine winner
        return rQueue.isEmpty() ? "Dire" : "Radiant";
    }
}
