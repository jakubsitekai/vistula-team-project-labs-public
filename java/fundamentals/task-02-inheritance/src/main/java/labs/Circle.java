package labs;
public class Circle extends Shape { 
  private double radius;
  public Circle(String name, double radius){
     super("circle");
     this.radius = radius;
    } 
    public double area(){
      return Math.PI*radius*radius;
    }
   }
