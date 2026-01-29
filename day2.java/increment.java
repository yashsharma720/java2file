import java.util.Scanner;
// package day2.java;

public class increment {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int x=sc.nextInt();
    // System.out.println("print of current number"+x+"\npostfix  positive number"+(x++)+"\nprefix  positive nnumber"+(++x)+"\n negative number postfix"+(x--));
    System.out.println("print  of current number"+x);
    System.out.println("postfix positive number"+x++);
    System.out.println("prefix positive number"+(++x));
    System.out.println("postfix negative number"+(x--));

        System.out.println(x);
    sc.close();

    }

}