import java.util.Arrays;

public class BinarySearch_AndInsert {
    public static void main(String[] args) {
        int[] arr={1,3,5,7,9};
        int[] arr2=new int[arr.length+1];
        int target=10;
        int a=0;
        int left=0;
        int right=arr.length-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(arr[mid]==target){
                System.out.print("Found at: "+mid);
                return;
            }
            else if(arr[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
            a=left;
            System.out.println(a);
        }
        for(int i=0;i<arr2.length;i++){
            if(i==a){
                arr2[i]=target;
            }else{
                if(i>a){
                    arr2[i]=arr[i-1];
                }else{
                    arr2[i]=arr[i];
                }
            }
        }
        System.out.println(Arrays.toString(arr2));
    }
}
