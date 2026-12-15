
public class Min {
    public static void main(String[] args) {

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int currentSum = arr[0];
        int minSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            currentSum = Math.min(arr[i], currentSum + arr[i]);

            minSum = Math.max(minSum, currentSum);
        }

        System.out.println("Maximum Subarray Sum: " + minSum);
    }
}