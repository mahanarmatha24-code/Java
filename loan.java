import java.lang.*;
import java.util.Scanner;
class loan{
    public static void main (String args[]){
       	Scanner src=new Scanner(System.in);
	System.out.println("enter your age");
	int age=src.nextInt();
	if(age>20 && age<=25)
	{
	   System.out.println("enter your salary");
	   int salary=src.nextInt();
	   if(salary>20000)
	     {
		System.out.println("enter your loan amount");
		int loan=src.nextInt();
		if(loan<50000)
                   {
		     System.out.println("Approved loan");
	           } 
		else{
		     System.out.println("your loan amount limited is"+50000);
		    }
             }
         }
      else{
         System.out.println("invalid age");
          }
   }
}






