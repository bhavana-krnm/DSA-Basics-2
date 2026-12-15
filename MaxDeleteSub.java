public class MaxDeleteSub {
    public static void main(String[] args) {
        int[] a={1,-2,0,3};
        int keep=a[0];
        int delete=0;
        int max=a[0];

        for(int i=1;i<a.length;i++){
            int newDelete=Math.max(keep,delete+a[i]);
            keep=Math.max(a[i],keep+a[i]);
            delete=newDelete;
            max=Math.max(max,Math.max(keep,delete));
        }
        System.out.println(max);
    }
}