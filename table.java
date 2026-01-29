import java.util.Scanner;
public class table {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number=");
        int n=sc.nextInt();
        int c=0;
        for(int i=1;i<=10;i++){
           c=n*i;
           System.out.println(c); 
        }
        sc.close();
    }
    
}
