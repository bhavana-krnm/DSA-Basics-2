public class MaxAlternatingSum {
    public static void main(String[] args) {
        int[] a={1,-2,3,-4,5,6,-7};
        int max=a[0];

        for(int i=0;i<a.length;i++){
            int sum=a[i];
            max=Math.max(max,sum);

            for(int j=i+1;j<a.length;j++){
                if((a[j]>0 && a[j-1]>0) ||
                   (a[j]<0 && a[j-1]<0)){
                    break;
                }

                sum+=a[j];
                max=Math.max(max,sum);
            }
        }
        System.out.println(max);
    }
}