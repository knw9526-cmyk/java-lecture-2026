package ch03.Answer2;

public class Test11 {
    static void main() {
        //for문
        int sum = 0;

        for (int i = 2; i < 100; i += 2) {
            sum += i;


            System.out.println("합계 : " + sum);
        }
        int num = 0;
        int i = 2;

        while (i < 100) {
            num += i;
            i += 2;
        }

        System.out.println("합계 : " + num);


    }
}
