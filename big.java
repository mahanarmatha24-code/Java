import java.lang.*;
import java.util.Scanner;
class Number{
public static void main (String args[]){
Scanner bg=new Scanner(System.in);
System.out.println("enter number a");
int a=bg.nextInt();
System.out.println("enter number b");
int b=bg.nextInt();
String c=(a>b)?"A number is bigger":"B number is bigger";
System.out.println("The biggest number is"+c);
}
}
