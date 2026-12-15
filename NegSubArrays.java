public class NegSubArrays {
    public static void main(String[] args) {
        int[] a={1,-2,3,-4,5};
        int count=0;
        for(int i=0;i<a.length;i++){
            int sum=0;
            for(int j=i;j<a.length;j++){
                sum=sum+a[j];
                if(sum<0){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
