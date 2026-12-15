public class MaxSubIndices {
    public static void main(String[] args) {
        int[] a={1,-2,3,4,-1};
        int max=a[0];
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
        System.out.println("Max Sum: "+max);
        System.out.println("Start: "+start);
        System.out.println("End: "+end);
    }
}