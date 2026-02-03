import java.lang.*;
import java.util.Scanner;
class Even{
public static void main (String args[]){
Scanner ev=new Scanner(System.in);
System.out.println("enter your number");
int num=ev.nextInt();
if(num%2==0)
{
System.out.println("Even number");
}
else
{
System.out.println("Odd number");
}
}
}
