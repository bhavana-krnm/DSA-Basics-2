public class MinSubByTwoLoops {
    public static void main(String[] args) {
        int[] a={1,2,3,4};
        int min=a[0];
        for(int i=0;i<a.length;i++){
            int sum=0;
            for(int j=i;j<a.length;j++){
                sum=sum+a[j];
                if(sum<min){
                    min=sum;
                }
            }
        }
        System.out.println(min);
    }
}
