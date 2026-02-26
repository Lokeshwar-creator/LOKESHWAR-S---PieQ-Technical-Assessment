import java.util.*;
public class balancedparanthesis
{
   public static void main(String[]args)
   {
    Scanner sc=new Scanner(System.in);
    String s=sc.next();
    Stack<Character> st=new Stack<>();
    for (char c:s.toCharArray())
    {
        if(c=='(' || c=='{' || c=='[')
        {
            st.push(c);
        }
        else
        {
            if(st.isEmpty())
            {
                System.out.println("Not balanced");
                return;
            }
            char top=st.pop();
            if((c==')' && top!='(') || (c=='}' && top!='{') || (c==']' && top!='['))
            {
                System.out.println("Not balanced");
                return;
            }
        }
    }
   }
}