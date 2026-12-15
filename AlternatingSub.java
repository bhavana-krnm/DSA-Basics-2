public class AlternatingSub {
    public static void main(String[] args) {
        int[] a={2,3,4,5,7,8,9};
        int max=0;

        for(int i=0;i<a.length;i++){
            int count=1;

            for(int j=i+1;j<a.length;j++){
                if(a[j]%2!=a[j-1]%2){
                    count++;
                }
                else{
                    break;
                }
            }
            max=Math.max(max,count);
        }
        System.out.println(max);
    }
}