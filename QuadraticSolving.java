public class QuadraticSolving {
    public static void main(String[] args)
    {
        int a = 13 , b = 0 , c =  10;
        float discriminant = b * b - 4 * a * c;
        System.out.println("The discriminant is: " + discriminant);

        if (discriminant > 0)
        {
            System.out.println("The roots are real and different.");    
        }
        else if (discriminant == 0)
        {
            System.out.println("The roots are real and same.");
        }
        else
        {
            System.out.println("The roots are complex and different.");
        }
    }
}
