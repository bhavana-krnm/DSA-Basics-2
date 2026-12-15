import java.util.*;

public class LongestDivisibleK {
    public static void main(String[] args) {
        int[] a={2,4,3,6};
        int k=3;
        int sum=0,max=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);

        for(int i=0;i<a.length;i++){
            sum+=a[i];
            int rem=((sum%k)+k)%k;

            if(map.containsKey(rem)){
                max=Math.max(max,i-map.get(rem));
            }
            else{
                map.put(rem,i);
            }
        }
        System.out.println(max);
    }
}