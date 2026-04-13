package ch02.Answer;

public class TestPage04 {
    static void main()

    {
        int a = 20, b = 100, c = 33;
        int center = 0;
        if (a >= b && a <= c) {
            center = a;
        }
        if (a >= c && a <= b) {
            center = a;
        } else if (b >= a && a <= c || b <= a && b >= c) {
            center = b;
        } else {
            center = 0;
        }
        System.out.println("세 숫자");

    }
}
