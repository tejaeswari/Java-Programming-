public class commandArguments_task3 {
    public static void main(String[] args)
    {
        int count = args.length;
        for(int i = 0;i<count;i++)
        {
            for(int j = 0;j<count;j++)
            {
                int a = Integer.parseInt(args[j]);
                int b = Integer.parseInt(args[j+1]);
                if(a>b)
                {
                    int temp = a;
                    a = b;
                    b = temp;
                }
            }
        }
    }
}
