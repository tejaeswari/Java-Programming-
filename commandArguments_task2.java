public class commandArguments_task2 {
    public static void main(String[] args)
    {
        int count = args.length;
        int sum = 0;
        for(int i=0;i<count;i++)
        {
            int a = Integer.parseInt(args[i]);
            sum = sum + (a*a);
        }
        System.out.println("Sum of squares: " + sum);
    }
}
