import java.util.*;

public class FirstNegativeK {
    public static void main(String[] args) {
        int[] a={12,-1,-7,8,-15,30,16,28};
        int k=3;
        Queue<Integer> q=new LinkedList<>();

        for(int i=0;i<a.length;i++){
            if(a[i]<0){
                q.add(i);
            }

            if(i>=k-1){
                while(!q.isEmpty() && q.peek()<=i-k){
                    q.poll();
                }

                System.out.print(q.isEmpty()?0:a[q.peek()]+" ");
            }
        }
    }
}