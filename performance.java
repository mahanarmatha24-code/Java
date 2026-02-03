import java.lang.*;
import java.util.Scanner;
class score{
public static void main (String args[]){
Scanner st=new Scanner(System.in);
System.out.println("enter your score level");
int score=st.nextInt();
if(score>90 && score<=100)
{
System.out.println("Excellent");
}
else if(score>70 && score<=90)
{
System.out.println("Very good");
}
else if(score>50 && score<=70)
{
System.out.println("Good");
}
else if(score>30 && score<=50)
{
System.out.println("Poor");
}
else
{
System.out.println("Very poor");
}
}
}