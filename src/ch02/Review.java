package ch02;

public class Review {
    static void main() {
        boolean isTrue = true;
        boolean isBig = 5 > 3;
        boolean isLogical = 5 > 3 && 10 < 5;
        String userID = "knw9526";
        String userPW = "123123123";
        if (isLogical) {
            System.out.println("참일때 출력");
        } else {
            System.out.println("else 일때 출력");
        }

        if (userID == "knw9526" && userPW == "123123123") {
            System.out.println("로그인 성공");
        }
        int grade = 6;
        switch (grade) {
            case 1:
                System.out.println("1등급 소고기 한근에 30000");
                break;
            case 2:
                System.out.println("2등급 소고기 한근에 20000");
                break;
            case 3:
                System.out.println("3등급 소고기 한근에 10000");
                break;
            default:
                System.out.println("!식용불가!");
        }

        /*String order = "후라이드";
        int price = 0;
        switch (order) {
            case "와퍼":
                price = 7000;
            break;

            case "빅맥":
                price = 6000;
                break;

            case  "블랙와퍼":
                price = 8000;
                break;

            default:
                price = 3000;
        }
        System.out.println("주문하신" + order+ "는 가격 : "+price);*/


//        price = switch (order) {
//            case "와퍼" -> 7000;
//            case "빅맥","칠리버거" -> 6000;
//            case "블랙와퍼" -> 8000;
//            default -> 3000;
//        };
//        System.out.println("주문하신" + order+ "는 가격 : "+price);


        String command = "save";
        switch (command) {
            case "save" -> System.out.println("저장");

            case "delete" -> System.out.println("삭제");

            case "copy" -> System.out.println("복사");

            default ->  System.out.println("잘못된 명령어");
        }

        }
    }

