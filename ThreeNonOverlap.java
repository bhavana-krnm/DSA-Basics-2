public class ThreeNonOverlap {
    public static void main(String[] args) {
        int[] a={1,2,1,2,6,7,5,1};
        int k=2;
        int max=Integer.MIN_VALUE;

        int[] p=new int[a.length+1];

        for(int i=0;i<a.length;i++){
            p[i+1]=p[i]+a[i];
        }

        for(int i=0;i<=a.length-3*k;i++){
            int s1=p[i+k]-p[i];

            for(int j=i+k;j<=a.length-2*k;j++){
                int s2=p[j+k]-p[j];

                for(int l=j+k;l<=a.length-k;l++){
                    int s3=p[l+k]-p[l];
                    max=Math.max(max,s1+s2+s3);
                }
            }
        }
        System.out.println(max);
    }
}