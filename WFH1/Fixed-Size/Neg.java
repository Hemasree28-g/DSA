import java.util.*;

public class Neg {

    public static void main(String[] args) {

        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};

        int k = 3;

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < arr.length; i++) {

            // Store negative element indexes
            if (arr[i] < 0) {
                q.add(i);
            }

            // Remove indexes outside the window
            if (!q.isEmpty() && q.peek() <= i - k) {
                q.poll();
            }

            // Process window after it reaches size k
            if (i >= k - 1) {

                if (q.isEmpty()) {
                    System.out.print("0 ");
                } else {
                    System.out.print(arr[q.peek()] + " ");
                }
            }
        }
    }
}