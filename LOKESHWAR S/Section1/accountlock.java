import java.util.*;
public class accountlock
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        String password=sc.next();
        int attempts=0;
        while(attempts<3)
        {
            if(password.equals("password123"))
            {
                System.out.println("Login successful");
                return;
            }
            else
            {
                attempts++;
                System.out.println("Incorrect password. Attempts left: "+(3-attempts));
                if(attempts==3)
                {
                    System.out.println("Account locked");
                }
            }
        }
    }
}