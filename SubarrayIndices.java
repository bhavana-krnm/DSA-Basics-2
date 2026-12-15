public class SubarrayIndices{
    public static void main(String[] args){
        int arr[]={1,2,3,4};
        int n=arr.length;

        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                System.out.println("Start: "+i+" End: "+j);
            }
        }
    }
}