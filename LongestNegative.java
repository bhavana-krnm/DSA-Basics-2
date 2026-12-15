public class LongestNegative {
    public static void main(String[] args) {
        int[] a={-1,-2,3,-4,-5,-6,2,-7};
        int max=0;

        for(int i=0;i<a.length;i++){
            int count=0;
            for(int j=i;j<a.length;j++){
                if(a[j]<0){
                    count++;
                }
                else{
                    break;
                }
            }
            if(count>max){
                max=count;
            }
        }
        System.out.println(max);
    }
}