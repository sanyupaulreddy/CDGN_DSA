import java.util.*;
public class ArrayEx{
    public static void main(String[] args){
        int arr1[]={1,2,3,4,5,6};
        int[] arr2=Arrays.copyOf(arr1,10);
        System.out.println(Arrays.toString(arr2));

        int arr3[]={10,11,12,13,14,15,16,17};
        int[] arr4=Arrays.copyOfRange(arr3, 2, 5);
        System.out.println(Arrays.toString(arr4));
    }
}