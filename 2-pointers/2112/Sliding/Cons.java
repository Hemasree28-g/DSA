public class Cons {
    public static void main(String[] args) {
        int[] arr={2,1,5,1,3,2};
        int k=3;
        int win=0;
        for(int i=0;i<k;i++)
        {
            win +=arr[i];
        }
        int max=win;
        for(int i=k;i<arr.length;i++)
        {
            win = win-arr[i-k]+arr[i];
            max=Math.max(max, win);
        }
        System.out.println(max);
    }
}
