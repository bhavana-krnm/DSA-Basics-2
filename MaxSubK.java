public class MaxSubK {
    public static void main(String[] args) {
        int[] a={2,1,5,1,3,2};
        int k=3;
        int max=a[0];

        for(int i=0;i<=a.length-k;i++){
            int sum=0;
            for(int j=i;j<i+k;j++){
                sum=sum+a[j];
            }
            if(sum>max){
                max=sum;
            }
        }
        System.out.println(max);
    }
}