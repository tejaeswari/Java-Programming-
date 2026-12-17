import java.lang.*;
import java.util.*;
public class anagrams {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first string: ");
        String str1 = sc.nextLine();
        System.out.println("enter the second string: ");
        String str2 = sc.nextLine();

        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        str1 = str1.replace(" ", "");
        str2 = str2.replace(" ", "");

        if(str1.length() != str2.length())
        {
            System.out.println("The two strings are not anagrams.");
            return;
        }

        ArrayList<Character> arr1 = new ArrayList<>();
        for (Character c : str1.toCharArray()) {
            arr1.add(c);
        }
        ArrayList<Character> arr2 = new ArrayList<>();
        for (Character c : str2.toCharArray()) {
            arr2.add(c);
        }

        for(Character c : arr1)
        {
            if(arr2.contains(c))
            {
                arr2.remove(c);
            }
            else
            {
                System.out.println("The two strings are not anagrams.");
                return;
            }
        }

        if(arr2.isEmpty())
        {
            System.out.println("The two strings are anagrams.");
        }
        else
        {
            System.out.println("The two strings are not anagrams.");
        }
        
    }
}
