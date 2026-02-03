import java.lang.*;
import java.util.Scanner;
class buzz{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("enter your number");
int num=src.nextInt();
if(num%5==0)
{
System.out.println("Buzz");
}
else
{
System.out.println("Not Buzz");
}
}
}
