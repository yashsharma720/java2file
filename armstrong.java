import java.util.Scanner;
public class armstrong {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int a=0,b=0,c=0,f=n;
       while(n>0){
        a=n%10;
        b=a*a*a;
        c=c+b;
        n=n/10;
       }
    //    System.out.println(c);
       if(f==c){
        System.out.println("its the  armstrong number");

       }else{
        System.out.println("its the non armstrong number");
       }
       sc.close();
    }
}
