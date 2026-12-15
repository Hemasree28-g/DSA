public class CircularPro {
    public static void main(String[] args) {

        int[] arr = {2, 3, -2, 4};

        int maxProduct = arr[0];
        int minProduct = arr[0];
        int result = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int num = arr[i];

            if (num < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            maxProduct = Math.max(num, maxProduct * num);

            minProduct = Math.min(num, minProduct * num);

            result = Math.max(result, maxProduct);
        }

        System.out.println("Maximum Product: " + result);
    }
}