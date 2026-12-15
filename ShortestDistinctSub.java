import java.util.*;

public class ShortestDistinctSub {
    public static void main(String[] args) {
        int[] a={1,2,2,3,1,4,3};
        HashSet<Integer> set=new HashSet<>();

        for(int x:a){
            set.add(x);
        }

        int min=a.length;
        int start=0,end=0;

        for(int i=0;i<a.length;i++){
            HashSet<Integer> temp=new HashSet<>();

            for(int j=i;j<a.length;j++){
                temp.add(a[j]);

                if(temp.size()==set.size()){
                    if(j-i+1<min){
                        min=j-i+1;
                        start=i;
                        end=j;
                    }
                    break;
                }
            }
        }

        System.out.println("Length: "+min);
        for(int i=start;i<=end;i++){
            System.out.print(a[i]+" ");
        }
    }
}