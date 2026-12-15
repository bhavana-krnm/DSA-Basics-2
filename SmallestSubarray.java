public class SmallestSubarray{
    public static void main(String[] args){
        int arr[]={1,2,3,4};
        int target=5;
        int n=arr.length;
        int min=Integer.MAX_VALUE;

        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=arr[j];

                if(sum>target){
                    if(j-i+1<min){
                        min=j-i+1;
                    }
                    break;
                }
            }
        }
        System.out.println(min);
    }
}