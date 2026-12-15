import java.util.*;
public class count_char {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char ch = sc.next().charAt(0);
        str = String.join("", str.split(" "));
        char[] chars = str.toCharArray();
        int count = 0;
        for(char c : chars)
        {
            if(c == ch)
            {
                count++;
            }
        }
        System.out.println("Number of occurrences of '" + ch + "': " + count);
    }
}
