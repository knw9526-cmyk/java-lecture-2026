package ch02.Answer;
//5문제
import java.util.Scanner;

public class TestPage05 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("정수 3개 입력 >> ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("삼각형이 됩니다.");
        } else {
            System.out.println("삼각형이 될 수 없습니다.");
        }
    }
}
