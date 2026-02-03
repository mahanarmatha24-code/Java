import java.lang.*;
import java.util.Scanner;
class discount{
public static void main (String args[]){
Scanner dt=new Scanner(System.in);
System.out.println("enter your discount number");
int num=dt.nextInt();
if(num>20)
{
System.out.println("big discount");
}
else
{
System.out.println("normal discount");
}
}
}