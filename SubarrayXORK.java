import java.util.*;

public class SubarrayXORK {
    public static void main(String[] args) {
        int[] a={4,2,2,6,4};
        int k=6;
        int xor=0,count=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);

        for(int i=0;i<a.length;i++){
            xor^=a[i];

            count+=map.getOrDefault(xor^k,0);
            map.put(xor,map.getOrDefault(xor,0)+1);
        }
        System.out.println(count);
    }
}