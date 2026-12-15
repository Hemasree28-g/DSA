public class Over {
    public static void main(String[] args) {

        int[] arr = {0, 6, 5, 2, 2, 5, 1, 9, 4};

        int L = 1;
        int M = 2;

        int result = Math.max(
            maxSum(arr, L, M),
            maxSum(arr, M, L)
        );

        System.out.println("Maximum Sum: " + result);
    }

    static int maxSum(int[] arr, int L, int M) {

        int n = arr.length;

        int sumL = 0;
        int sumM = 0;

        for (int i = 0; i < L; i++) {
            sumL += arr[i];
        }

        for (int i = L; i < L + M; i++) {
            sumM += arr[i];
        }

        int maxL = sumL;
        int result = sumL + sumM;

        for (int i = L + M; i < n; i++) {

            sumL = sumL - arr[i - L - M] + arr[i - M];
            maxL = Math.max(maxL, sumL);

            sumM = sumM - arr[i - M] + arr[i];

            result = Math.max(result, maxL + sumM);
        }

        return result;
    }
}