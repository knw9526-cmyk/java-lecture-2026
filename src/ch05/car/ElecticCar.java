package ch05.car;

public class ElecticCar extends Car {
      void move() {
       System.out.println("전기차가 삐르게 움직입니다.");
    }
    void charge() {
        System.out.println("충전합니다.");
    }

    //override규칙
    //1. 이름이 같아야 함
    //2. 반환타입이 같아야 한다.
    //3. 매개변수의 타입, 갯수, 순서가 같아야 한다.
}



