package ch02.Answer;

public class TestPage06 {
    static void main() {
        int num = 36;
        int ten =num / 10;
        int one =num % 10;
        int count = 0;
        if (ten % 3 == 0) {
            count++;
        }
        if (one % 3 == 0) {
            count++;
        }
        if (count == 1) {
            System.out.println("박수 짝");
        } else if(count == 2) {
            System.out.println("박수 짝짝");
        }
        }

    }

