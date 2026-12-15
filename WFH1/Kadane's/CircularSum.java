public class  CircularSum{
    public static void main(String[] args) {

        int[] arr = {5, -3, 5};

        int totalSum = 0;

        int currentMax = arr[0];
        int maxSum = arr[0];

        int currentMin = arr[0];
        int minSum = arr[0];

        for (int i = 0; i < arr.length; i++) {

            totalSum += arr[i];

            if (i > 0) {

                // Kadane's algorithm for maximum sum
                currentMax = Math.max(arr[i], currentMax + arr[i]);
                maxSum = Math.max(maxSum, currentMax);

                // Kadane's algorithm for minimum sum
                currentMin = Math.min(arr[i], currentMin + arr[i]);
                minSum = Math.min(minSum, currentMin);
            }
        }

        // If all elements are negative
        if (maxSum < 0) {
            System.out.println("Maximum Circular Sum: " + maxSum);
        } else {

            int circularMax = totalSum - minSum;

            int result = Math.max(maxSum, circularMax);

            System.out.println("Maximum Circular Sum: " + result);
        }
    }
}