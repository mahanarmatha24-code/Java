import java.lang.*;
import java.util.Scanner;
class cmd{
public static void main (String args[]){
Scanner ad=new Scanner(System.in);
System.out.println("enter a");
int a=ad.nextInt();
System.out.println("enter b");
int b=ad.nextInt();
System.out.println("enter c");
int c=ad.nextInt();
if((a+c)>b)
{
System.out.println("a+c is greather than b");
}
else
{
System.out.println("b is greather than a+c");
}
}
}