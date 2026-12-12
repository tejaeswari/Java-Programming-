class AreaOfTriangle{
    double base;
    double height;
    double calculatearea()
    {
        return 0.5*base*height;
    }
}

public class Area_of_triangle {
    public static void main(String[] args) {
        AreaOfTriangle area1 = new AreaOfTriangle();

        area1.base = 10;
        area1.height = 20;

        double area;

        area = area1.calculatearea();

        System.out.println("Area of Triangle = "+area);
    }
}
