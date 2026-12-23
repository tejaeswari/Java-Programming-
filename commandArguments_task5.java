public class commandArguments_task5 {
    public static void main(String[] args) {
        int count = args.length;
        int mul = 1;
        for(int i = 0;i<count;i++)
        {
            int a = Integer.parseInt(args[i]);
            mul = mul*a;
        }
        System.out.println("the product of the args is "+mul);
    }
}
