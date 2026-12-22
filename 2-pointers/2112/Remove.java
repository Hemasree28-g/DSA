import java.util.*;

public class Remove {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 4, 4};

        int i = 0;

        for (int j = 1; j < arr.length; j++) {
            if (arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];
            }
        }

        int uniqueCount = i + 1;

        System.out.println("Unique elements: " + uniqueCount);

        for (int k = 0; k < uniqueCount; k++) {
            System.out.print(arr[k] + " ");
        }
    }
}