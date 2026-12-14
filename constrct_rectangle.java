class rectangle {
    double width;
    double height;

    rectangle(double w, double h)
    {
        width = w;
        height = h;
    }

    void doublesizes(rectangle a)
    {
        a.width *= 2;
        a.height *= 2;
    }

    public static void main(String[] args)
    {
        rectangle r = new rectangle(10.0, 20.0);
        System.out.println("before doubling: width = "+r.width+" "+"height = "+r.height);
        r.doublesizes(r);
        System.out.println("after doubling: width = "+r.width+" "+"height = "+r.height);

    }
}
