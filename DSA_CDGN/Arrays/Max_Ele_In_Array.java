import java.util.Arrays;
public class Max_Ele_In_Array {
    public static int max_ele_Arr(int[] arr){
       int max=arr[0];
       for(int i=1;i<arr.length;i++){
            if(arr[i]> max){
                max=arr[i];
            }
       } 
       return max;
    }
   public static void main(String[] args) {
        int arr[]={ 10,13,12,11,15,16,8};
        int maxele=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>maxele){
                maxele=arr[i];
            }
        }
        System.out.println("Using Method: "+max_ele_Arr(arr));
        System.out.println("Using Directly: "+maxele);
        Arrays.sort(arr);
        System.out.println("Using In built methods: " +arr[arr.length-1]);
    }
}
