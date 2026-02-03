import java.lang.*;
import java.util.Scanner;
class attendance{
public static void main (String args[]){
Scanner ad=new Scanner(System.in);
System.out.println("enter your attendance percentage");
int num=ad.nextInt();
if(num<=75)
{
System.out.println("warning");
}
else
{
System.out.println("Allowed");
}
}
}