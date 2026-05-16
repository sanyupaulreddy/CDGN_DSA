import java.util.Arrays;
public class Min_Ele_In_Array {
    public static int min_ele_Arr(int[] arr){
       int min=arr[0];
       for(int i=1;i<arr.length;i++){
            if(arr[i]< min){
                min=arr[i];
            }
       } 
       return min;
    }
   public static void main(String[] args) {
        int arr[]={ 10,13,12,11,15,16,8};
        int minele=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<minele){
                minele=arr[i];
            }
        }
        System.out.println("Using Method: "+min_ele_Arr(arr));
        System.out.println("Using Directly: "+minele);
        Arrays.sort(arr);
        System.out.println("Using In built methods the minimum is: " +arr[0]);
        System.out.println("Using In built methods the maximum is: " +arr[arr.length-1]);
    }
}
