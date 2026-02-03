import java.lang.*;
import java.util.Scanner;
class blood{
public static void main (String args[]){
Scanner bd=new Scanner(System.in);
System.out.println("enter your weight");
int num=bd.nextInt();
if(num<50)
{
System.out.println("cannot donate");
}
else
{
System.out.println("can donate");
}
}
}