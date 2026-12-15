public class MinAverageK {
    public static void main(String[] args) {
        int[] a={1,12,-5,-6,50,3};
        int k=4;
        int sum=0,min=Integer.MAX_VALUE;

        for(int i=0;i<k;i++){
            sum+=a[i];
        }
        min=sum;

        for(int i=k;i<a.length;i++){
            sum+=a[i]-a[i-k];
            min=Math.min(min,sum);
        }
        System.out.println((double)min/k);
    }
}