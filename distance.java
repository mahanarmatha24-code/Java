import java.lang.*;
import java.util.Scanner;
class distance{
public static void main (String args[]){
Scanner de=new Scanner(System.in);
System.out.println("enter your frist distance");
int fristdistance=de.nextInt();
System.out.println("enter your second distance");
int seconddistance=de.nextInt();
if(fristdistance>seconddistance)
{
System.out.println("distance one is longer");
}
else
{
System.out.println("distance two is longer");
}
}
}