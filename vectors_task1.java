import java.util.*;
public class vect_duplicate {
    public  static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        Vector<Integer> list =  new Vector<>();

        for(int i = 0; i< n ;i++)
        {
            list.add(sc.nextInt());
        }

        Vector<Integer> newlist = new Vector<>();

        for(int i = 0;i<list.size();i++)
        {
            if(newlist.contains(list.get(i)))
            {
                continue;
            }
            else
            {
                newlist.add(list.get(i));
            }
        }
        System.out.println(newlist);
    }
}
