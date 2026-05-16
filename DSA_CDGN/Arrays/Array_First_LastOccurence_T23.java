class Array_First_LastOccurence_T23{
    public static void main(String[] args) {
        int arr[]={2,4,10,10,10,18,20};
        int a=10;
        int b=0;
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==a){
                count=count+1;
            }
            if(arr[i]==10 && arr[i+1]==a && b==0){
                System.out.println("Starting: "+i);
                b=b+1;
            }
            if(arr[i]==a && arr[i+1]!=a){
                System.out.println("Ending: "+i);
            }
        }
        System.out.println("Count is: "+count);
    }
}