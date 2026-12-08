package labs;
public class Rectangle extends Shape {
    private final double width;
    private final double height;

    public Rectangle(double width,double height){
        super("rectangle");
            this.width=width;
            this.height=height;
        }

        @Override
        public double area(){

        return this.width*this.height;

    }
}
