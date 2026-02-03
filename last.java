import java.lang.*;
import java.util.Scanner;
class Zero{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("enter your number");
int num=src.nextInt();
if(num%10==0)
{
System.out.println(num+"ends with 0");
}
else
{
System.out.println(num+"does not end with 0");
}
}
}
