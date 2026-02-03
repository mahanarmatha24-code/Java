import java.lang.*;
import java.util.Scanner;
class cold{
public static void main (String args[]){
Scanner cd=new Scanner(System.in);
System.out.println("enter your temperature");
int temp=cd.nextInt();
if(temp<15)
{
System.out.println("cold");
}
else
{
System.out.println("warm");
}
}
}