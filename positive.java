import java.lang.*;
import java.util.Scanner;
class Positive{
public static void main (String args[]){
Scanner ps=new Scanner(System.in);
System.out.println("enter number");
int num=ps.nextInt();
if(num>0)
{
System.out.println("positive");
}
else
{
System.out.println("negative");
}
}
}