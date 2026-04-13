package ch05.answer.sh;

public class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void area() {
        System.out.println("원 넓이: " + (3.14 * radius * radius));
    }
}
