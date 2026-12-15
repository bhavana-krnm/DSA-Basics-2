import java.util.*;

public class LongestSubK {
    public static void main(String[] args) {
        int[] a={1,2,3,-2,2,1};
        int k=5;
        int sum=0,max=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);

        for(int i=0;i<a.length;i++){
            sum+=a[i];

            if(map.containsKey(sum-k)){
                max=Math.max(max,i-map.get(sum-k));
            }

            map.putIfAbsent(sum,i);
        }
        System.out.println(max);
    }
}