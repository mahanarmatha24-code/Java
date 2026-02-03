import java.lang.*;
import java.util.Scanner;
class celsius 
{
public static void main(String args[])
{
Scanner ci=new Scanner(System.in);
System.out.println("f number is");
int f=ci.nextInt();
double celsius=(f-32)*519;
System.out.println("convert of fahren"+f);
System.out.println("celsius of f"+celsius);
}
}