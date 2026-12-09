package labs;
public class Circle extends Shape {
    public double radius;
     public Circle(String name, double radius)
     { super("circle");}
      public double area(){return Math.PI * radius * radius;} }

