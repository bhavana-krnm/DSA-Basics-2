public class TwoDifferentLength {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6};
        int k1=2,k2=3;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<=a.length-k1;i++){
            int sum1=0;
            for(int x=i;x<i+k1;x++){
                sum1+=a[x];
            }

            for(int j=0;j<=a.length-k2;j++){
                if(j+k2<=i || j>=i+k1){
                    int sum2=0;
                    for(int y=j;y<j+k2;y++){
                        sum2+=a[y];
                    }
                    max=Math.max(max,sum1+sum2);
                }
            }
        }
        System.out.println(max);
    }
}