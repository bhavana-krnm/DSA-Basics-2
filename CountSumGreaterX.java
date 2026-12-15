public class CountSumGreaterX {
    public static void main(String[] args) {
        int[] a={2,1,5,1,3,2};
        int k=3,x=5;
        int sum=0,count=0;

        for(int i=0;i<k;i++){
            sum+=a[i];
        }
        if(sum>x){
            count++;
        }

        for(int i=k;i<a.length;i++){
            sum+=a[i]-a[i-k];

            if(sum>x){
                count++;
            }
        }
        System.out.println(count);
    }
}