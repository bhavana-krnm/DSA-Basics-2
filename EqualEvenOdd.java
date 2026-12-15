import java.util.*;

public class EqualEvenOdd {
    public static void main(String[] args) {
        int[] a={2,1,4,3};
        int sum=0,count=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);

        for(int i=0;i<a.length;i++){
            if(a[i]%2==0){
                sum++;
            }
            else{
                sum--;
            }

            count+=map.getOrDefault(sum,0);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        System.out.println(count);
    }
}