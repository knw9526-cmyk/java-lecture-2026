package ch03.Answer2;

public class Test10 {
    static void main() {
        int[] scores = {55, 70, 85, 40, 90, 60, 72, 70, 88, 55, 40, 20, 34};
        int count = 0;

        for (int score : scores) {
            if (score >= 60) {
                System.out.println(score);
                count++;
            }
        }
        System.out.println("합격자 수 :" + count);
    }
}
