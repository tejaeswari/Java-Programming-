public class commandArguments_task1 {
    public static void main(String[] args)
    {
        int count = args.length;
        if (count==0)
            {
                System.out.println("No arguments are passed.please pass the arguments");
            }    
        else
            {
                for(int i=0;i<count;i++)
                {
                    System.out.println(args[i]);
                }
            } 
    }
}
