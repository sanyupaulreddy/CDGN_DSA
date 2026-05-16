public class SecondMinimum {
    public static int secondMin(int arr[]){
        int a=Integer.MAX_VALUE;
        int b=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
    
            if(arr[i]<a){
                b=a;
                a=arr[i];
            }else{
                if(arr[i]<b && arr[i]!=a){
                    b=arr[i];
                }
            }
        }
         if(b==Integer.MAX_VALUE){
                return 0;
            }
        return b;
    }
    public static void main(String[] args) {
        int arr[]={ 1,1,1,1,1};
        System.out.println(secondMin(arr));
    }
}
