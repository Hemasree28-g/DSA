import java.util.*;

public class MaxDis {

    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 3, 4, 3, 5};

        HashSet<Integer> set = new HashSet<>();

        int left = 0;
        int max = 0;
        int start = 0;

        for (int right = 0; right < arr.length; right++) {

            while (set.contains(arr[right])) {

                set.remove(arr[left]);

                left++;
            }

            set.add(arr[right]);

            if (set.size() > max) {

                max = set.size();

                start = left;
            }
        }

        System.out.println("Maximum distinct elements: " + max);

        System.out.println("Subarray:");

        for (int i = start; i < start + max; i++) {

            System.out.print(arr[i] + " ");
        }
    }
}