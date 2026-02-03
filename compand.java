import java.lang.*;
import java.util.Scanner;
class Compand
{
public static void main(String args[])
{
Scanner sp=new Scanner(System.in);
System.out.println("p number is");
int p=sp.nextInt();
System.out.println("r number is");
int r=sp.nextInt();
double compand=p+(p*r/100);
System.out.println("p number is"+p);
System.out.println("r number is"+r);
System.out.println("total number is "+compand);
}
}