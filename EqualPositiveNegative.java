import java.util.*;

public class EqualPositiveNegative {
    public static void main(String[] args) {
        int[] a={1,-2,3,-4,5,0};
        int sum=0,max=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);

        for(int i=0;i<a.length;i++){
            if(a[i]>0){
                sum++;
            }
            else if(a[i]<0){
                sum--;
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