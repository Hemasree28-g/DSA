public class EvenSub {

    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 3, 8};

        int count = 0;
        int total = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 == 0) {

                count++;

                total += count;

            } else {

                count = 0;
            }
        }

        System.out.println("Total even subarrays: " + total);
    }
}