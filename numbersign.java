import java.util.Scanner;
public class numbersign {
    public  static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        if(n>0){
            System.out.println("its the positive number");

        }else if(n<0){
            System.out.println("its the  negative number");

        }else{
            System.out.println("its the zero number");
        }
        sc.close();
    }
}
