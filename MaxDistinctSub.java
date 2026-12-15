import java.util.*;

public class MaxDistinctSub {
    public static void main(String[] args) {
        int[] a={1,2,2,3,1,4};
        int max=0,start=0,end=0;

        for(int i=0;i<a.length;i++){
            HashSet<Integer> set=new HashSet<>();

            for(int j=i;j<a.length;j++){
                set.add(a[j]);

                if(set.size()>max){
                    max=set.size();
                    start=i;
                    end=j;
                }
            }
        }

        System.out.println("Distinct: "+max);
        for(int i=start;i<=end;i++){
            System.out.print(a[i]+" ");
        }
    }
}