import java.lang.*;
import java.util.Scanner;
class leap{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("enter year");
int year=src.nextInt();
if(year%4==0)
{
System.out.println("leap year");
}
else
{
System.out.println("Not leap year");
}
}
}
