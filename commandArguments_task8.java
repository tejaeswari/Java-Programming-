public class commandArguments_task8 {
    public static void main(String[] args) {
        int count = args.length;
        int found = 0;
        String s = "good";
        for(int i = 0;i<count;i++)
        {
            String s1 = args[i];
            if(s1.equals(s))
            {
                found = 1;
                break;
            }
        }
        if(found == 1)
        {
            System.out.println("found");
        }
        else
        {
            System.out.println("not found");
        }
    }
}
