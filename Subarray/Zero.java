
import java.util.HashSet;

public class Zero {
    public static void main(String[] args) {

        int[] arr = {4, 2, -3, 1, 6};

        HashSet<Integer> set = new HashSet<>();

        int sum = 0;
        boolean found = false;

        set.add(0);

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if (set.contains(sum)) {
                found = true;
                break;
            }

            set.add(sum);
        }

        if (found) {
            System.out.println("Zero-sum subarray exists");
        } else {
            System.out.println("Zero-sum subarray does not exist");
        }
    }
}