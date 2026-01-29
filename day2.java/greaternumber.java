import java.util.Scanner;
public class greaternumber{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in );
        System.out.println("Enter first number:");
        int a=sc.nextInt();
        System.out.println("Enter second number:");
        int b=sc.nextInt();
        System.out.println("enter the third number");
        int c=sc.nextInt();
        if(a>b){
            System.out.println(" the  greater number is " + a);
        }else if(b>c){
            System.out.println(" the greater number is " + b);
        }else{
            System.out.println("the greater number is "+c);
        }
        sc.close();
}
}
    

