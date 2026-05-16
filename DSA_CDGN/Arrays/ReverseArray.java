import java.util.*;
public class ReverseArray{
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        int[] arr1=new int[arr.length];
        int j=0;
        for(int i=arr.length-1;i>=0;i--){
            arr1[j]=arr[i];
            j++;
        }
        System.out.println(Arrays.toString(arr1));
        System.out.println();
    }
}