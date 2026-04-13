package ch04;

public class CircleTest {
    static void main() {
        Circle circle = new Circle();
        circle.radius = 10;
        circle.name = "파인애플 피자";
        double area = circle.getArea();
        System.out.println(circle.name + "의 면적" + area + "입니다.");


    }
}
