import java.lang.*;
import java.util.Scanner;
class bank{
public static void main (String args[]){
Scanner bk=new Scanner(System.in);
System.out.println("check your balance");
int num=bk.nextInt();
if(num<1000)
{
System.out.println("low balance");
}
else
{
System.out.println("balance ok");
}
}
}