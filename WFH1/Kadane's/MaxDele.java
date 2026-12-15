public class MaxDele {
    public static void main(String[] args) {

        int[] arr = {1, -2, 0, 3};

        int noDelete = arr[0];
        int oneDelete = 0;

        int result = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int previous = noDelete;

            noDelete = Math.max(arr[i], noDelete + arr[i]);

            oneDelete = Math.max(previous, oneDelete + arr[i]);

            result = Math.max(result, Math.max(noDelete, oneDelete));
        }

        System.out.println("Maximum Sum: " + result);
    }
}