public class SecondLargest {
    public static void main(String[] args) {
        int[] arr={12,1,5,6,16};
        int maximum=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>maximum){
                maximum=arr[i];
            }
        }
        // System.out.println(maximum);
        int max2=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max2 && arr[i]!=maximum ){
                max2=arr[i];
                if(max2==maximum){
                    
                }
            }
        }
        System.out.println(max2);
    }
}
