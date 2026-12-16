public class OddSub {

    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 2, 7};

        int count = 0;
        int total = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 != 0) {

                count++;

                total += count;

            } else {

                count = 0;
            }
        }

        System.out.println("Total odd subarrays: " + total);
    }
}