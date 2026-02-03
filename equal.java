import java.lang.*;
import java.util.Scanner;
class Equal{
public static void main (String args[]){
Scanner ev=new Scanner(System.in);
System.out.println("enter your number 1");
int a=ev.nextInt();
System.out.println("enter your number 2");
int b=ev.nextInt();
System.out.println("enter your number 3");
int c=ev.nextInt();
if(a==b && b==c)
{
System.out.println("All are equal");
}
else if(b==a && a==b)
{
System.out.println("Two number are equal");
}
else
{
System.out.println("All are different");
}
}
}
