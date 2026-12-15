public class MaxNonAdjacentSum {
    public static void main(String[] args) {
        int[] a={2,1,4,9};
        int incl=a[0];
        int excl=0;

        for(int i=1;i<a.length;i++){
            int temp=incl;
            incl=Math.max(excl+a[i],incl);
            excl=temp;
        }
        System.out.println(Math.max(incl,excl));
    }
}