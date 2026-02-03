import java.lang.*;
import java.util.Scanner;
class Bmi
{
public static void main(String args[])
{
Scanner bm=new Scanner(System.in);
System.out.println("weight number is");
int w=bm.nextInt();
System.out.println("height number is");
int h=bm.nextInt();
int bmi=w/(h*h);
System.out.println("number of weight"+w);
System.out.println("number of height"+h);
System.out.println("total number of bmi"+bmi);
}
}