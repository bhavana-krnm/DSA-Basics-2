public class EvenSubCount {
    public static void main(String[] args) {
        int[] a={2,4,3,6,8};
        int count=0;

        for(int i=0;i<a.length;i++){
            for(int j=i;j<a.length;j++){
                if(a[j]%2!=0){
                    break;
                }
                count++;
            }
        }
        System.out.println(count);
    }
}