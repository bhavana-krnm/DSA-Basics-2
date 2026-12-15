import java.util.*;

public class EqualZeroOne {
    public static void main(String[] args) {
        int[] a={0,1,0,1,1,0};
        int sum=0,max=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);

        for(int i=0;i<a.length;i++){
            if(a[i]==0){
                sum--;
            }
            else{
                sum++;
            }

            if(map.containsKey(sum)){
                max=Math.max(max,i-map.get(sum));
            }
            else{
                map.put(sum,i);
            }
        }
        System.out.println(max);
    }
}