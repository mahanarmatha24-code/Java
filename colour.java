import java.lang.*;
import java.util.Scanner;
class Traffic{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("Enter the Traffic colour");
String signal=src.next();
switch(signal)
{
case "red":
System.out.println("Stop");
break;
case "yellow":
System.out.println("wait");
break;
case "green":
System.out.println("Go");
break;

default:
System.out.println("invalid colour");
}
}
}
