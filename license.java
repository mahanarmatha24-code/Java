import java.lang.*;
import java.util.Scanner;
class license{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("enter your age");
int age=src.nextInt();
if(age>=18)
{
		System.out.println("check eye test");
            String eye=src.next();
         if(eye.equals("pass"))
    {
    System.out.println("pass license approved");
   }
  else
  {
     System.out.println("Fail due to your eye checkup");
}
}
               
                
else{
	System.out.println("Rejected due to age");
}
}
}