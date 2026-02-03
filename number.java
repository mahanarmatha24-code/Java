import java.lang.*;
import java.util.Scanner;
class Number{
public static void main (String args[]){
Scanner nb=new Scanner(System.in);
System.out.println("enter your number");
int num=nb.nextInt();
if(num>999)
{
System.out.println("large number");
}
else
{
System.out.println("small number");
}
}
}