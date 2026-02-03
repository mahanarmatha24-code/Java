import java.lang.*;
import java.util.Scanner;
class hours
{
public static void main(String args[])
{
Scanner hs=new Scanner(System.in);
System.out.println("h number is");
int h=hs.nextInt();
System.out.println("m number is");
int m=hs.nextInt();
int minutes=h*60;
System.out.println("number of hours"+h);
System.out.println("number of minutes"+m);
System.out.println("total number of "+minutes);
}
}