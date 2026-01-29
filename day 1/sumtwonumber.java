import java.util.Scanner;
public class sumtwonumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter  the. first number");
        int a=sc.nextInt();
        System.out.print("enter the second  number");
        int b=sc.nextInt();
        int c=0;
        c=a+b;
        System.out.println(" sum of the two number="+c);
        sc.close();
    }
}
