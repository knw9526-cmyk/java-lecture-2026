package ch03.Answer2;

public class Test09 {
    static void main() {
        for (int i = 1; i <= 5; i++) {
            if (i % 2 == 0) continue;

            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

