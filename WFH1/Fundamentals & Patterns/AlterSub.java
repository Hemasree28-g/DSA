public class AlterSub {

    public static void main(String[] args) {

        int[] arr = {2, 3, 4, 7, 8, 9, 10};

        int count = 1;
        int max = 1;

        int start = 0;
        int maxStart = 0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] % 2 != arr[i - 1] % 2) {

                count++;

            } else {

                count = 1;
                start = i;
            }

            if (count > max) {

                max = count;
                maxStart = start;
            }
        }

        System.out.println("Longest length: " + max);

        System.out.println("Longest subarray:");

        for (int i = maxStart; i < maxStart + max; i++) {

            System.out.print(arr[i] + " ");
        }
    }
}