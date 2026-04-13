package ch03.Answer2;

public class Test08 {
    static void main() {
        for (int i = 1; i <= 100; i++) {
            if (i % 7 == 0) {
                break;
            }
            System.out.println(i);
        }
    }
}
