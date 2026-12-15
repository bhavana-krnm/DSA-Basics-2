import java.util.*;

public class ReplaceKNegative {
    public static void main(String[] args) {
        int[] a={-1,2,-3,4,-2,5};
        int k=2;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<a.length;i++){
            int sum=0;
            ArrayList<Integer> list=new ArrayList<>();

            for(int j=i;j<a.length;j++){
                sum+=a[j];

                if(a[j]<0){
                    list.add(a[j]);
                }

                Collections.sort(list);

                int temp=sum;
                for(int x=0;x<Math.min(k,list.size());x++){
                    temp-=list.get(x);
                }

                max=Math.max(max,temp);
            }
        }
        System.out.println(max);
    }
}