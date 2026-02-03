import java.lang.*;
import java.util.Scanner;
class Admission{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("enter your mark");
int mark=src.nextInt();
if(mark>75)
{
System.out.println("verify document");
    
    System.out.println("confrim admission");
   }
  else
  {
     System.out.println("low cutoff");
}
}
               
                
else{
	System.out.println("Admission rejected");
}
}
}