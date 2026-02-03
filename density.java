import java.lang.*;
import java.util.Scanner;
class density
{
public static void main(String args[])
{
Scanner dy=new Scanner(System.in);
System.out.println("m number is");
double m=dy.nextDouble();
System.out.println("v number is");
int v=dy.nextInt();
double density=m/v;
System.out.println("mass number is"+m);
System.out.println("volume number is"+v);
System.out.println("density of is"+density);
}
}