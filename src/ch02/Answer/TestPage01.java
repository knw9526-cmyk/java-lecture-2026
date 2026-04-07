package ch02.Answer;
//1번문제
import java.util.Scanner;

public class TestPage01 {
    static void main() {

        System.out.println("원을 입력하면 달러 바꿔줍니다");

        Scanner scanner = new Scanner(System.in);

        int won = scanner.nextInt();

        System.out.println("원화를 입력하세요");

        double dollar = won / 1500.0;

        //System.out.println(won + "원은 $" + dollar + "입니다.");

        System.out.printf("%d은 $%.3f입니다.",won,dollar,"입니다");

    }
    {

        Scanner scanner = new Scanner(System.in);

        System.out.print("2자리수 정수 입력(10~99) >> ");
        int num = scanner.nextInt();

        int ten = num / 10;
        int one = num % 10;

        if (ten == one) {
            System.out.println("Yes! 10의 자리와 1의 자리가 같습니다.");
        } else {
            System.out.println("No! 서로 다릅니다.");
        }
    }
}

















