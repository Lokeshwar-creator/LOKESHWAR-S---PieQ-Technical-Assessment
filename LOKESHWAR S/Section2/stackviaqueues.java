import java.util.*;
public class stackviaqueues
{
    public static void main(String[]args)
    {
        Queue<Integer> q1=new LinkedList<>();
        Queue<Integer> q2=new LinkedList<>();
        q1.add(1);
        q1.add(2);
        q1.add(3);
        q1.add(4);
        q1.add(5);
        while(!q1.isEmpty())
        {
            q2.add(q1.remove());
        }
        while(!q2.isEmpty())
        {
            System.out.println(q2.remove());
        }
        
}