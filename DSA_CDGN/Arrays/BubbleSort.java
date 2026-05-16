import java.util.Arrays;
public class BubbleSort {
    public static int[] bubbleSort(int[] arr){
         for(int i=0;i<arr.length;i++){
            // boolean swapped=false;
            // if (swapped=true) {
            //     break;
            // }
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    // swapped=true;
                }
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr={12,4,1,5,-6};
         int count=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    count++;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(count);
    }
}
