public class MinSum {
    public static void main(String[] args) {
        int[] arr={1,2,3};
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=0;j<arr.length;j++){
                sum =sum+arr[j];
                if(sum<min){
                    min=sum;
                }
            }
        }
        System.out.println(min);
    }
}
