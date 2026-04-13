package ch03.Answer2;

public class Test00 {
    static void main() {

        int[] nums = {
                12, 48, 23, 45, 34,
                17, 49, 25, 99, 14,
                88, 20, 66, 11, 19,
                30, 65, 21, 10, 15,
                13, 18, 50, 16, 24
        };

int snail = 5;
            for (int i = 0; i < snail; i++ ) {
            for (int j = 0; j < snail; j++) {
                System.out.print(nums[i + j * snail] + "\t");
            }
            System.out.println();
        }
    }
}
