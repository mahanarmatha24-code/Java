import java.lang.*;
import java.util.Scanner;
class pricerange{
public static void main (String args[]){
Scanner pc=new Scanner(System.in);
System.out.println("enter your price range");
int price=pc.nextInt();
if(price>10000 && price<=20000)
{
System.out.println("Premium product");
}
else if(price>5000 && price<=10000)
{
System.out.println("High range");
}
else if(price>3000 && price<=5000)
{
System.out.println("Mid range");
}
else if(price>1000 && price<=3000)
{
System.out.println("Buget range");
}
else
{
System.out.println("cheap");
}
}
}