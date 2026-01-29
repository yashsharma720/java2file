import java.util.Scanner;
public class pallindrome {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  the number");
        int n=sc.nextInt();
        int a=0,c=0,f=n;
        while(n>0){
              a=n%10;
              c=c*10+a;
             
              n=n/10;
        }
         System.out.println(c);
        if(f==c){
            System.out.println("its the pallinfrome number");

        }else{
            System.out.println("its the non pallindrome number");
        }
          
          sc.close();  
        }
    }


