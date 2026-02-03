import java.lang.*;
import java.util.Scanner;
class divi{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("enter your number");
int num=src.nextInt();
if(num%2==0 && num%3==0)
{
System.out.println("Its divisible by both");
}
else
{
System.out.println("Please change number");
}
}
}
