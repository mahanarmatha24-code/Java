import java.lang.*;
import java.util.Scanner;
class Fizz{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("enter your number");
int num=src.nextInt();
if(num%15==0)
{
System.out.println("FizzBuzz");
}
else
{
System.out.println("Not FizzBuzz");
}
}
}
