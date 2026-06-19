package week4;
abstract class Shape {

    abstract double area();
}

class Rectangle extends Shape {

    double l, w;

    Rectangle(double l, double w) {
        this.l = l;
        this.w = w;
    }

    double area() {
        return l * w;
    }
}

class Circle extends Shape {

    double r;

    Circle(double r) {
        this.r = r;
    }

    double area() {
        return 3.14 * r * r;
    }
}

class Triangle extends Shape {

    double b, h;

    Triangle(double b, double h) {
        this.b = b;
        this.h = h;
    }

    double area() {
        return 0.5 * b * h;
    }
}

public class ShapeAreaCalculator {

    public static void main(String[] args) {

        Shape s1 = new Rectangle(5, 3);
        Shape s2 = new Circle(7);
        Shape s3 = new Triangle(6, 4);

        double total = 0;

        double a1 = s1.area();
        System.out.println("Rectangle: " + a1);
        total += a1;

        double a2 = s2.area();
        System.out.println("Circle: " + a2);
        total += a2;

        double a3 = s3.area();
        System.out.println("Triangle: " + a3);
        total += a3;

        System.out.println("Total: " + total);
    }
}