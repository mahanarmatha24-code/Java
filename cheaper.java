import java.lang.*;
import java.util.Scanner;
class price{
public static void main (String args[]){
Scanner pc=new Scanner(System.in);
System.out.println("enter price one");
int priceone=pc.nextInt();
System.out.println("enter price two");
int pricetwo=pc.nextInt();
if(priceone<pricetwo)
{
System.out.println("price one is cheaper");
}
else
{
System.out.println("price two is cheaper");
}
}
}