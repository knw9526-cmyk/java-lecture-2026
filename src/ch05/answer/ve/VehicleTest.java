package ch05.answer.ve;

public class VehicleTest {
    static void main() {

        Car car = new Car();
        car.brand = "현대";
        car.speed = 0;

        car.accelerate();

        System.out.println("브랜드 : " + car.brand);
        System.out.println("속도 : " + car.speed);
}
}