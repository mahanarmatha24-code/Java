import java.lang.*;
import java.util.Scanner;
class loss
{
public static void main(String args[])
{
Scanner ls=new Scanner(System.in);
System.out.println("cost number is");
int cost=ls.nextInt();
System.out.println("selling number is");
int selling=ls.nextInt();
int loss=cost-selling;
System.out.println("number of costprice"+cost);
System.out.println("number of sellingprice"+selling);
System.out.println("total number of loss"+loss);
}
}