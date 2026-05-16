import java.util.Arrays;
public class BubbleSortDescending {
    public static int[] bubbleSort(int[] arr){
         for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]<arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr={2,4,1,5,6};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]<arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        int[] nums={12,10,4,23,16};
        System.out.println(Arrays.toString(arr));
        bubbleSort(nums);
        System.out.println(Arrays.toString(nums));
    }
}
