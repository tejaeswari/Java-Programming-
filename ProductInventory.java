public class ProductInventory {
    String itemname;
    int itemcode;
    double itemsstock;

    ProductInventory()
    {
        itemname = "unknown";
        itemcode = 0;
        itemsstock = 0;
    }
    
    ProductInventory(String productname, int productcode, double stock)
    {
        itemname = productname;
        itemcode = productcode;
        itemsstock = stock;
    }

    void productdetails()
    {
        System.out.println("Product name:"+itemname);
        System.out.println("Product code:"+itemcode);
        System.out.println("Product stock:"+itemsstock);
    }

    public static void main(String[] args)
    {
        ProductInventory product1 = new ProductInventory();
        ProductInventory product2 = new ProductInventory("laptop", 20261326, 5000);

        product1.productdetails();
        product2.productdetails();
    }
    
}
