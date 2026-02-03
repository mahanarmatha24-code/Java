import java.lang.*;
import java.util.Scanner;
class Bmi{
public static void main (String args[]){
Scanner bi=new Scanner(System.in);
System.out.println("enter your weight");
int bmi=bi.nextInt();
if(bmi>35 && bmi<=40)
{
System.out.println("Severely obese");
}
else if(bmi>30 && bmi<=35)
{
System.out.println("Obese");
}
else if(bmi>25 && bmi<=30)
{
System.out.println("Overweight");
}
else if(bmi>18 && bmi<=25)
{
System.out.println("Normal");
}
else
{
System.out.println("Underweight");
}
}
}