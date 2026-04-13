package ch03.Answer2;

import java.util.Scanner;

public class Test14 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("소문자 알파벳 하나를 입력하셈 >> ");
        char ch = sc.next().charAt(0);

        for (char i = ch; i >= 'a'; i--) {
            for (char j = 'a'; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
