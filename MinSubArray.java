public class MinSubArray {
    public static void main(String[] args) {

        int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int currentsum = arr[0];
        int minsum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            currentsum=Math.min(arr[i],currentsum+arr[i]);
            minsum=Math.max(minsum,currentsum);

        }
        
        System.out.println("Maximum Subarray Sum: " + minsum);
    }
}
