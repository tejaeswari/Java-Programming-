import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int i = 0;i<n;i++)
        {
            String s = sc.next();
            if(s.length() < 8 || s.length() > 30)
            {
                System.out.println("Invalid");
            }
            else if(Character.isDigit(s.charAt(0)) || s.charAt(0)=='_')
            {   
                System.out.println("Invalid");
            }
            else 
            {
                int flag = 0;
                for(int j = 0;j<s.length();j++)
                {
                    char ch = s.charAt(j);
                    if(!Character.isLetterOrDigit(ch) && ch != '_')
                    {
                        flag++; 
                        break;   
                    }   
                }
                
                if(flag > 0)
                    {
                        System.out.println("Invalid");
                    }
                    else
                    {
                        System.out.println("Valid");
                    }
            }
        }
    }
}
