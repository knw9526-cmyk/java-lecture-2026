package ch02.Answer;

//7. 숫자를 입력받아 3~5는 봄, 6~8은 여름, 9~11은 가을, 12,1,2는 겨울,
//그 외의 숫자를 입력한 경우 잘못입력을 출력하는 프로그램을 작성하라.
//if-else 문과 switch 둘 다 이용해볼 것.
//
//달을 입력하세요(1~12) >> 9
//
//가을
public class TestPage07 {
    static void main() {
        int num = 4;
        String season = null;
        season = switch (num) {
            case 3, 4, 5 -> "봄";
            case 6, 7, 8 -> "여름";
            case 9, 10, 11 -> "가을";
            default -> "겨울";
        };
        System.out.println(num + "월은 " + season + "입니다.");
    }
}
