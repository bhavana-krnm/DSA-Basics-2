public class TwoNonOverlap {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6};
        int k=2;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<=a.length-k;i++){
            int sum1=0;
            for(int j=i;j<i+k;j++){
                sum1+=a[j];
            }

            for(int x=i+k;x<=a.length-k;x++){
                int sum2=0;
                for(int y=x;y<x+k;y++){
                    sum2+=a[y];
                }

                max=Math.max(max,sum1+sum2);
            }
        }
        System.out.println(max);
    }
}