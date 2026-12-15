public class AtMostKOdd {
    public static void main(String[] args) {
        int[] a={2,1,4,3,6,5,8};
        int k=2;
        int left=0,odd=0,max=0;

        for(int right=0;right<a.length;right++){
            if(a[right]%2!=0){
                odd++;
            }

            while(odd>k){
                if(a[left]%2!=0){
                    odd--;
                }
                left++;
            }
            max=Math.max(max,right-left+1);
        }
        System.out.println(max);
    }
}