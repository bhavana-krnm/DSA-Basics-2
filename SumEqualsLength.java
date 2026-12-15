import java.util.*;

public class SumEqualsLength {
    public static void main(String[] args) {
        int[] a={1,2,1};
        int sum=0,count=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);

        for(int i=0;i<a.length;i++){
            sum+=a[i]-1;

            count+=map.getOrDefault(sum,0);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        System.out.println(count);
    }
}