package ch03.Answer2;

import java.util.Scanner;

public class Test13 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("정수를 입력해 >> ");
        int num = sc.nextInt();

        for (int i = num; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
