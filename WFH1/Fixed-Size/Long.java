public class Long {

    public static void main(String[] args) {

        int[] arr = {2, 1, 3, 4, 5, 6, 7};

        int k = 2;

        int left = 0;
        int count = 0;
        int max = 0;
        int start = 0;

        for (int right = 0; right < arr.length; right++) {

            // Count odd numbers
            if (arr[right] % 2 != 0) {
                count++;
            }

            // Shrink window if odd count exceeds k
            while (count > k) {

                if (arr[left] % 2 != 0) {
                    count--;
                }

                left++;
            }

            // Update maximum length
            if (right - left + 1 > max) {

                max = right - left + 1;

                start = left;
            }
        }

        System.out.println("Longest length: " + max);

        System.out.println("Subarray:");

        for (int i = start; i < start + max; i++) {

            System.out.print(arr[i] + " ");
        }
    }
}