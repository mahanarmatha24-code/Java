import java.lang.*;
import java.util.Scanner;
class Salary{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("enter your salary");
int salary=src.nextInt();
if(salary>50000)
{
System.out.println("High salary");
}
else
{
System.out.println("Normal salary");
}
}
}
