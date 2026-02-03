import java.lang.*;
import java.util.Scanner;
class kilometers
{
public static void main(String args[])
{
Scanner ks=new Scanner(System.in);
System.out.println("m number is");
int m=ks.nextInt();
System.out.println("km number is");
int km=ks.nextInt();
int meters=km*1000;
System.out.println("number of meter"+m);
System.out.println("number of kilometers"+km);
System.out.println("total number of "+meters);
}
}