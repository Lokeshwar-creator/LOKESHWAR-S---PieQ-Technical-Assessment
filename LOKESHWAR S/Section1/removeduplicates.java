import java.util.*;
public class removeduplicates
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        HashSet<Integer> hs=new HashSet<>();
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            hs.add(sc.nextInt());
        }
        for(int i:hs)
        {
            System.out.print(i+" ");
        }
    }
}