import java.lang.*;
import java.util.Scanner;
class Mark{
public static void main (String args[]){
Scanner mk=new Scanner(System.in);
System.out.println("enter your mark");
int mark=mk.nextInt();
if(mark>35)
{
System.out.println("pass");
}
else if(mark>30 && mark<34)
{
System.out.println("Re-Appear");
}
else
{
System.out.println("Fail");
}
}
}