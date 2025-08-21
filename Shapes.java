
abstract class Shape {
    public abstract double calculateArea();
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        setRadius(radius);
    }

    public void setRadius(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Invalid radius");
        }
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        setLength(length);
        setWidth(width);
    }

    public void setLength(double length) {
        if (length < 0) {
            throw new IllegalArgumentException("Invalid length");
        }
        this.length = length;
    }

    public void setWidth(double width) {
        if (width < 0) {
            throw new IllegalArgumentException("Invalid width");
        }
        this.width = width;
    }


    public double calculateArea() {
        return length * width;
    }
}
public class Shapes {
    public static void main(String[]args){
        Shape c= new Circle(0.00);
        Shape r = new Rectangle(24.45,23.68);
        System.out.println("Area of circle : "+ c.calculateArea());
        System.out.println("Area of rectangle : " + r.calculateArea());

    }
}
