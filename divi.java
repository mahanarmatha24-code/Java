import java.lang.*;
import java.util.Scanner;
class Divi{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("enter your number");
int num=src.nextInt();
if(num%5==0 && num%11==0)
{
System.out.println("divisible by both");
}
else if(num%5==0)
{
System.out.println(num+"Divisible by 5");
}
else if(num%11==0)
{
System.out.println(num+"Divisible by 11");
}
else
{
System.out.println(num+"Not divisible by 5 or 11");
}
}
}
