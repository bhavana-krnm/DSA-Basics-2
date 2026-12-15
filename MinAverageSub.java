public class MinAverageSub {
    public static void main(String[] args) {
        int[] a={1,12,-5,-6,50,3};
        double min=Double.POSITIVE_INFINITY;
        int start=0,end=0;

        for(int i=0;i<a.length;i++){
            double sum=0;
            for(int j=i;j<a.length;j++){
                sum=sum+a[j];
                double avg=sum/(j-i+1);

                if(avg<min){
                    min=avg;
                    start=i;
                    end=j;
                }
            }
        }
        System.out.println("Average: "+min);
        for(int i=start;i<=end;i++){
            System.out.print(a[i]+" ");
        }
    }
}