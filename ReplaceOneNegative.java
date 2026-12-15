public class ReplaceOneNegative {
    public static void main(String[] args) {
        int[] a={-1,2,-3,4};
        int max=Integer.MIN_VALUE;
        boolean found=false;

        for(int i=0;i<a.length;i++){
            if(a[i]<0){
                found=true;
                int[] b=a.clone();
                b[i]=0;

                int sum=0;
                for(int j=0;j<b.length;j++){
                    sum=Math.max(b[j],sum+b[j]);
                    max=Math.max(max,sum);
                }
            }
        }

        if(!found){
            int sum=0;
            for(int x:a){
                sum=Math.max(x,sum+x);
                max=Math.max(max,sum);
            }
        }
        System.out.println(max);
    }
}