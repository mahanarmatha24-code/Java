import java.lang.*;
import java.util.Scanner;
class weight{
public static void main (String args[]){
Scanner wt=new Scanner(System.in);
System.out.println("enter your weight");
int weight=wt.nextInt();
if(weight>90 && weight<=120)
{
System.out.println("very heavy");
}
else if(weight>70 && weight<=90)
{
System.out.println("heavy");
}
else if(weight>50 && weight<=70)
{
System.out.println("Normal weight");
}
else if(weight>30 && weight<=50)
{
System.out.println("light weight");
}
else
{
System.out.println("very light");
}
}
}