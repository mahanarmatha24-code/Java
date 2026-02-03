import java.lang.*;
import java.util.Scanner;
class payment{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("Enter your payment");
int payment=src.nextInt();
if(payment>1000)
{
		System.out.println("Payment sucess");
                System.out.println("Your receipt is generated");
                System.out.println("Order status Updated");
}
else{
	System.out.println("payment failed message");
}
}
}