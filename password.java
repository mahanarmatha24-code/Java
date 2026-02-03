import java.lang.*;
import java.util.Scanner;
class password{
public static void main (String args[]){
Scanner src=new Scanner(System.in);
System.out.println("Enter your Username");
String uname=src.next();
if(uname.equals("Admin"))
{
	System.out.println("enter your password");
	int password=src.nextInt();
	if(password == 12345)
	{
		System.out.println("Login Successful");
	}
	else{
		System.out.println("Invalid password");
	}
}
else{
	System.out.println("Invalid username");
}
}
}

