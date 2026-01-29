import java.util.Scanner;
public class marksgpa{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
         System.out.print("enter the marks");
   
        int marks=sc.nextInt();
        System.out.print("enter the gpa");
        
        float gpa=sc.nextFloat();
       System.out.println(marks);
       System.out.println(gpa);
    
       sc.close();
    }
    
    
}