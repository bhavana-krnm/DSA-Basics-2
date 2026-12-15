public class MaxProductSub {
    public static void main(String[] args) {
        int[] a={2,3,-2,4};
        int max=a[0],min=a[0],ans=a[0];

        for(int i=1;i<a.length;i++){
            int x=a[i];

            if(x<0){
                int temp=max;
                max=min;
                min=temp;
            }

            max=Math.max(x,max*x);
            min=Math.min(x,min*x);

            ans=Math.max(ans,max);
        }
        System.out.println(ans);
    }
}