import java.lang.*;
import java.util.Scanner;
class Eve{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("enter your number");
int num=src.nextInt();
if(num%2==0)
{
System.out.println(num+"Last digit number is even");
}
else
{
System.out.println(num+"Does not last digit is even");
}
}
}
