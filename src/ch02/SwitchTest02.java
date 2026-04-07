package ch02;

import java.time.LocalDate;
import java.util.Locale;

public class SwitchTest02 {
    static void main() {
        int month = 6;
        String season = null;
        season = switch (month) {
            case 3, 4, 5 -> "봄";


            case 6, 7, 8 -> "여름";


            case 9, 10, 11 -> "가을";


            default -> "겨울";
        };
        System.out.println(season);

        int day = 2;
        //switch 문
        switch (day) {
            case 1:
                System.out.println("월요일");
                break;

            case 2:
                System.out.println("화요일");
                break;

            case 3:
                System.out.println("수요일");
                break;

            case 4:
                System.out.println("목요일");
                break;

            case 5:
                System.out.println("금요일");
                break;

            case 6:
                System.out.println("토요일");
                break;

            case 7:
                System.out.println("일요일");
                break;

            default:
                System.out.println("x");
        }

        switch (day) {
            case 1 -> System.out.println("월요일");

            case 2 -> System.out.println("화요일");

            case 3 -> System.out.println("수요일");

            case 4 -> System.out.println("목요일");

            case 5 -> System.out.println("금요일");

            case 6 -> System.out.println("토요일");

            case 7 -> System.out.println("일요일");

            default -> System.out.println("x");
        }

        //LocalDate today = LocalDate.now();
        /*LocalDate today = LocalDate.of(2027, 4,7);
        System.out.println(today);
        System.out.println(today.getDayOfWeek().getValue());
        int day = today.getDayOfWeek().getValue();*/
        switch (day) {
            case 1 -> System.out.println("월요일");

            case 2 -> System.out.println("화요일");

            case 3 -> System.out.println("수요일");

            case 4 -> System.out.println("목요일");

            case 5 -> System.out.println("금요일");

            case 6 -> System.out.println("토요일");

            case 7 -> System.out.println("일요일");

            default -> System.out.println("x");
        }
    }
}





