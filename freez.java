import java.lang.*;
import java.util.Scanner;
class Freezes{
public static void main (String args[]){
Scanner fz=new Scanner(System.in);
System.out.println("enter freezes temperature");
int num=fz.nextInt();
if(num<0)
{
System.out.println("water freezes");
}
else
{
System.out.println("not frozen");
}
}
}
