public class MaxSumAtLeastK {
    public static void main(String[] args) {
        int[] a={1,2,-3,4,5,-1,6};
        int k=3;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<a.length;i++){
            int sum=0;
            for(int j=i;j<a.length;j++){
                sum+=a[j];

                if(j-i+1>=k){
                    max=Math.max(max,sum);
                }
            }
        }
        System.out.println(max);
    }
}