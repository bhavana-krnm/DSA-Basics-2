import java.util.*;

public class ZeroSumSub {
    public static void main(String[] args) {
        int[] a={4,2,-3,1,6};
        int sum=0;
        HashSet<Integer> set=new HashSet<>();
        set.add(0);

        boolean found=false;

        for(int i=0;i<a.length;i++){
            sum+=a[i];

            if(set.contains(sum)){
                found=true;
                break;
            }
            set.add(sum);
        }
        System.out.println(found);
    }
}