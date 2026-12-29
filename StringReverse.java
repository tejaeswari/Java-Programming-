
import java.util.*;
import java.lang.*;

public class Solution {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String a=sc.next();
        String s = "";
        
        for(int i = a.length()-1;i>=0;i--)
        {
            s = s+a.charAt(i);
        }
        
        if(s.compareTo(a) == 0)
        {
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
}



