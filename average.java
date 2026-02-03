import java.lang.*;
import java.util.Scanner;
class average
{
public static void main(String args[])
{
Scanner ag=new Scanner(System.in);
System.out.println("a number is");
int a=ag.nextInt();
System.out.println("b number is");
int b=ag.nextInt();
System.out.println("c number is");
int c=ag.nextInt();
int average=(a+b+c)/3;
System.out.println("a number is"+a);
System.out.println("b number is"+b);
System.out.println("c number is"+c);
System.out.println("total number is average"+average);
}
}