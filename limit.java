import java.lang.*;
import java.util.Scanner;
class speed{
public static void main (String args[]){
Scanner sp=new Scanner(System.in);
System.out.println("enter your speed");
int num=sp.nextInt();
if(num>60)
{
System.out.println("over speed");
}
else
{
System.out.println("safe speed");
}
}
}