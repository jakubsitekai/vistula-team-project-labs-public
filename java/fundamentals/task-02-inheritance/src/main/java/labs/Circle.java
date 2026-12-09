package labs;
public class Circle extends Shape 
{
    private final double radius;
    public Circle(double radius)
    { 
        super("circle");
        this.radius = radius;
    }
    public double area()
    {
        return 3.14*radius;
    }
}
