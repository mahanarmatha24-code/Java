import java.lang.*;
import java.util.Scanner;
class Ecommerce{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("enter your product");
int product=src.nextInt();
if(product>0)
{
System.out.println("enter your payment");
int payment=src.nextInt();
if(payment>0)
{

		System.out.println("product in stock");
    
    System.out.println("paid, connfrim order");
   }
  else
  {
     System.out.println("check payment");
}
}
               
                
else{
	System.out.println("out of stock");
}
}
}