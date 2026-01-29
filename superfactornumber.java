import java.util.Scanner;
public class superfactornumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int a=0,f=n;
        for(int i=1;i<n;i++){
            if(n%i==0){
                a=a+i;

            }
            // System.out.println(a);
        }
        if(f==a){
            System.out.println("its the  superfactor number");
        }else{
            System.out.println("its the non  super factor number");
        }
           sc.close();
        }
    
    }

