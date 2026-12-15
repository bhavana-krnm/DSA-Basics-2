public class CircularMaxSub {
    public static void main(String[] args) {
        int[] a={5,-3,5};
        int total=0,max=a[0],min=a[0];
        int maxSum=0,minSum=0;

        for(int i=0;i<a.length;i++){
            total+=a[i];

            maxSum=Math.max(a[i],maxSum+a[i]);
            max=Math.max(max,maxSum);

            minSum=Math.min(a[i],minSum+a[i]);
            min=Math.min(min,minSum);
        }

        if(max<0){
            System.out.println(max);
        }
        else{
            System.out.println(Math.max(max,total-min));
        }
    }
}