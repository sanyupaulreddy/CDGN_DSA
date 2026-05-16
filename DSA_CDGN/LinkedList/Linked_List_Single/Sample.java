import java.util.Scanner;
class Sample {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=4563;
        int count=4;
        int sum=0;
        while(num>0){
            if(count%2==0){
                int a=num%10;
                if(a%2!=0){
                    sum=sum+a;
                }
            }
            sum=sum/10;
            count=count-1;
        }
        System.out.print(sum);
    }
}