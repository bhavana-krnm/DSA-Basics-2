public class MinElementK {
    public static void main(String[] args) {
        int[] a={1,3,-1,-3,5,3,6,7};
        int k=3;

        for(int i=0;i<=a.length-k;i++){
            int min=a[i];

            for(int j=i;j<i+k;j++){
                min=Math.min(min,a[j]);
            }
            System.out.print(min+" ");
        }
    }
}