package ch05.answer.sh;

public class Rectangle extends Shape {
    int width;
    int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    void area() {
        System.out.println("사각형 넓이: " + (width * height));
    }
}