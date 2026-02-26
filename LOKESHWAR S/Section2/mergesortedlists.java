import java.util.*;
public class mergesortedlists
{ 
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        ArrayList<Integer> list1=new ArrayList<>();
        for(int i=0;i<n1;i++)
        {
            list1.add(sc.nextInt());
        }
        int n2=sc.nextInt();
        ArrayList<Integer> list2=new ArrayList<>();
        for(int i=0;i<n2;i++)
        {
            list2.add(sc.nextInt());
        }
        ArrayList<Integer> mergedlist=new ArrayList<>();
        for(int i=0;i<n1;i++)
        {
            mergedlist.add(list1.get(i));
        }
        for(int i=0;i<n2;i++)
        {
            mergedlist.add(list2.get(i));
        }
        Collections.sort(mergedlist);
    }
    System.out.println(mergedlist);
}