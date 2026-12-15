public class MaxSubElements {
    public static void main(String[] args) {
        int[] a={-2,1,-3,4,-1,2,1,-5};
        int max=Integer.MIN_VALUE;
        int start=0,end=0;

        for(int i=0;i<a.length;i++){
            int sum=0;
            for(int j=i;j<a.length;j++){
                sum=sum+a[j];
                if(sum>max){
                    max=sum;
                    start=i;
                    end=j;
                }
            }
        }

        for(int i=start;i<=end;i++){
            System.out.print(a[i]+" ");
        }
    }
}