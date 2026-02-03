import java.lang.*;
import java.util.Scanner;
class Salary{
public static void main (String args[]){
Scanner sy=new Scanner(System.in);
System.out.println("enter your salary");
int salary=sy.nextInt();
if(salary>50000)
{
System.out.println("high income");
}
else if(salary>30000 && salary<49999)
{
System.out.println("Medium income");
}
else
{
System.out.println("Low income");
}
}
}