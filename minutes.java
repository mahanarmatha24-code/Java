import java.lang.*;
import java.util.Scanner;
class minutes
{
public static void main(String args[])
{
Scanner ms=new Scanner(System.in);
System.out.println("s number is");
double s=ms.nextDouble();
System.out.println("m number is");
int m=ms.nextInt();
double seconds=m*60;
System.out.println("number of seconds"+s);
System.out.println("number of minutes"+m);
System.out.println("total number of "+seconds);
}
}