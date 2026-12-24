public class commandArguments_task6 {
    public static void main(String[] args) {
        int count = args.length;
        int value = 13;
        for(int i = 0;i<count;i++)
        {
            int a = Integer.parseInt(args[i]);
            if(value < a)
            {
                System.out.println(a);
            }
        }
    }
}
