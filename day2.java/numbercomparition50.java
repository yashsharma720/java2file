import java.util.Scanner;
public class numbercomparition50 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in );
        System.out.println("enter the numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
        if((a+b)>50){
            System.out.println("its the  greater number of the  50 ");
        }else{
            System.out.println("its less than of the  sum of two number");
        }
        sc.close();
    } 

}
