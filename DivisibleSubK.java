import java.util.*;

public class DivisibleSubK {
    public static void main(String[] args) {
        int[] a={4,5,0,-2,-3,1};
        int k=5;
        int sum=0,count=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);

        for(int i=0;i<a.length;i++){
            sum+=a[i];
            int rem=((sum%k)+k)%k;

            if(map.containsKey(rem)){
                count+=map.get(rem);
            }

            map.put(rem,map.getOrDefault(rem,0)+1);
        }
        System.out.println(count);
    }
}