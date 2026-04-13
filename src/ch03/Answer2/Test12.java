package ch03.Answer2;

public class Test12 {
    static void main() {
        int n[][] = {{1}, {1,2,3}, {1}, {1,2,3,4}, {1,2}} ;

        for (int [] row : n) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }

    }
}
