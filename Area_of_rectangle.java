class AreaOfRectangle{
    double length;
    double breadth;
    AreaOfRectangle(){
        length = 10;
        breadth = 20;
    }
    double calculatearea()
    {
        return length*breadth;
    }
}
public class Area_of_rectangle {
    public static void main(String[] args) {
        AreaOfRectangle area1 = new AreaOfRectangle();

        AreaOfRectangle area2 = new AreaOfRectangle();

        double area;
        area = area1.calculatearea();
        System.out.println("Area of a rectangle:"+area);

        area = area2.calculatearea();
        System.out.println("Area of a rectangle:"+area);
    }
}