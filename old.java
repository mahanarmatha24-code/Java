import java.lang.*;
import java.util.Scanner;
class Person{
public static void main (String args[]){
Scanner ps=new Scanner(System.in);
System.out.println("enter your first age");
int a=ps.nextInt();
System.out.println("enter your second age");
int b=ps.nextInt();
String c=(a>b)?"First is older":"Second is older";
System.out.println("The older person is"+c);
}
}