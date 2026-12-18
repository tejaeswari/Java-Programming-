import java.util.*;

class Product{
    Scanner sc = new Scanner(System.in);

    public double price = sc.nextDouble();
}

class DiscountedProduct extends Product
{
    Scanner sc = new Scanner(System.in);
    private double discountRate = sc.nextDouble();
    public void calculateSellingPrice()
    {
        if(discountRate > 0 && discountRate < 1)
        {
            double sp;
            sp = price*(1-discountRate);
            System.out.println("Rs."+ sp);
        }
        else
        {
            System.out.println("Not Applicable");
        }
    }
    public static void main(String[] args)
    {
        DiscountedProduct p1 = new DiscountedProduct();
        p1.calculateSellingPrice();
    }
}
