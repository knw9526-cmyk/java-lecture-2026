package ch03.Answer2;

public class Test03 {
    static void main() {

        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 5 == 0) {
              sum += i;
            }
        }
        System.out.println(sum);
    }
}
