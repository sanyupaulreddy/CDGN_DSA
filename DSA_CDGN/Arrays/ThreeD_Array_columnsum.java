public class ThreeD_Array_columnsum {
    public static void main(String[] args) {
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
        for(int i=0;i<3;i++){
            int sum=0;
            for(int j=0;j<3;j++){
                sum=sum+arr[j][i];
            }
            System.out.println("The sum for the " +i+" row is: "+sum);
        }
    }
}


