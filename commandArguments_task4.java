public class commandArguments_task4 {
    public static void main(String[] args) {
        int count = args.length;
        String s = " ";
        for(int i = count-1;i>=0;i--)
        {
            s = s + args[i];
        }
        System.out.println("the reverse of arguments is:"+s);
    }
}
