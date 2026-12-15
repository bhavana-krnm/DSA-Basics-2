import java.util.*;

public class AtMostKDistinct {
    public static void main(String[] args) {
        int[] a={1,2,1,2,3};
        int k=2;
        HashMap<Integer,Integer> map=new HashMap<>();
        int left=0,max=0;

        for(int right=0;right<a.length;right++){
            map.put(a[right],map.getOrDefault(a[right],0)+1);

            while(map.size()>k){
                map.put(a[left],map.get(a[left])-1);

                if(map.get(a[left])==0){
                    map.remove(a[left]);
                }
                left++;
            }
            max=Math.max(max,right-left+1);
        }
        System.out.println(max);
    }
}