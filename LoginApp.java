import java.util.Scanner;
public class LoginApp
{
  public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
System.out.print("enter your name");
String user=sc.nextLine();
System.out.print(" enter your password");
String pass=sc.nextLine();
if(user.equals("admin")&&pass.equals("12345"))
{System.out.println("login");

}
else
{
System.out.println("invalid");
}
}
}