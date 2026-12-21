
import java.util.*;
public class vow_cons {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        
        

        int vowels = 0, consonants = 0;

        for(char c : str.toCharArray())
        {
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
               c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U')
            {
                vowels++;
            }
            else if(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z')
            {
                consonants++;
            }
        }

        System.out.println("Number of vowels: " + vowels);
        System.out.println("Number of consonants: " + consonants);
    }
}
