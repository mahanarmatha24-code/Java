import java.lang.*;
import java.util.Scanner;
class Age{
public static void main (String args[]){
Scanner ag=new Scanner(System.in);
System.out.println("enter your age");
int age=ag.nextInt();
if(age<13)
{
System.out.println("Child");
}
else if(age>13 && age<19)
{
System.out.println("Teenager");
}
else if(age>20 && age<59)
{
System.out.println("Adult");
}
else
{
System.out.println("Senior citizen");
}
}
}
