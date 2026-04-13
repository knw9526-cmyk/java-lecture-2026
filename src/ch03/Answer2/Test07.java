package ch03.Answer2;

public class Test07 {
    static void main() {
        for (int dan = 2; dan <= 10; dan++) {
            for (int i = 1; i <= 10; i++) {
                if ((dan * i) % 2 == 0) {
                    System.out.println(dan + " x " + i + " = " + (dan * i));
                }
            }
        }
    }
}

