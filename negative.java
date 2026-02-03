import java.lang.*;
import java.util.Scanner;
class Negative{
public static void main (String args[]){
Scanner ns=new Scanner(System.in);
System.out.println("enter number");
int num=ns.nextInt();
String c=(num<0)?"Negative":"Positive";
System.out.println("The number is"+c);
}
}