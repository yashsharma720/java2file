import java.util.Scanner;
public class alldatatype {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        double doublevariable=sc.nextDouble();
        char ch=sc.next().charAt(0);
        float floatvariable=sc.nextFloat();
        
        System.out.println("interiger number="+n+"\n doublevariable number="+doublevariable+"\ncharacter="+ch+"\n flaot number="+floatvariable);
        sc.close();
    }
}
