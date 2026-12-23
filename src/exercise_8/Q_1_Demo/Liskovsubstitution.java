package exercise_8.Q_1_Demo;

class Rectangle{
    protected double width;
    protected double height;
    public Rectangle(double h, double w){
        this.width = w;
        this.height = h;
    }

    public double area(){
        return width*height;
    }
    public double get_width(){
        return this.width;
    }
    public double get_height(){
        return this.height;
    }
    public void set_width(double w){
        this.width = w;
    }
    public void set_height(double h){
        this.height = h;
    }

}

class Square extends Rectangle{
    public Square(double size){
        super(size,size);
    }
    @Override
    public void set_width(double w){
        width = height = w;
    }
    @Override
    public void set_height(double h){
        width = height = h;
    }
}
public class Liskovsubstitution {
    public static void main(String[] args){
        Square s = new Square(10);
        s.set_width(11);
        System.out.println("Area: " + s.area());
    }
}
