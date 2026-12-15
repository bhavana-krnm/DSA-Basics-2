public class MaxAverageK {
    public static void main(String[] args) {
        int[] a={1,12,-5,-6,50,3};
        int k=4;
        int sum=0,max=Integer.MIN_VALUE;

        for(int i=0;i<k;i++){
            sum+=a[i];
        }
        max=sum;

        for(int i=k;i<a.length;i++){
            sum+=a[i]-a[i-k];
            max=Math.max(max,sum);
        }
        System.out.println((double)max/k);
    }
}