import java.lang.*;
import java.util.Scanner;
class Calculator{
public static void main (String args[]){
Scanner mk=new Scanner(System.in);
System.out.println("enter the Arithmetic");
int arithmetic=mk.nextInt();
switch(arithmetic)
{
case 1:
System.out.println("plus");
break;
case 2:
System.out.println("Minus");
break;
case 3:
System.out.println("Multiply");
break;
case 4:
System.out.println("Divide");
break;
default:
System.out.println("invalid");
}
}
}
