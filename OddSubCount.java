public class OddSubCount {
    public static void main(String[] args) {
        int[] a={1,3,2,5,7};
        int count=0;

        for(int i=0;i<a.length;i++){
            for(int j=i;j<a.length;j++){
                if(a[j]%2==0){
                    break;
                }
                count++;
            }
        }
        System.out.println(count);
    }
}