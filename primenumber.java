public class primenumber {
    public static void main(String[] args) {
        int n = 13;
        int count = 0;
        if (n<=1)
        {
            System.out.println("not a prime number");
        }
        else
        {
            for(int i =2;i<n;i++)
            {
                if (n%i == 0)
                {
                    count++;
                    break;
                }

            }
            if(count==1)
            {
                System.out.println("not a prime number");
            }
            else{
                System.out.println("prime number");
            }
        }
    }
}
