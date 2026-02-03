import java.lang.*;
import java.util.Scanner;
class Pass{
public static void main (String args[]){
Scanner ps=new Scanner(System.in);
System.out.println("enter your mark");
int mark=ps.nextInt();
String c=(mark>34)?"Pass":"Fail";
System.out.println("The Student is"+c);
}
}