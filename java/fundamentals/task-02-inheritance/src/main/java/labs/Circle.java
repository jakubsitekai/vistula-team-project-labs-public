package labs;
public class Circle extends Shape {
    private final double radius;

    public Circle(double radius){
        super("circle");
        this.radius = radius;
    }

    @Override
    public double area(){

        return this.radius * this.radius * Math.PI;

    }
}
