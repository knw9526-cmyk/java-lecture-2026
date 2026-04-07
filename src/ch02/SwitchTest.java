package ch02;

public class  SwitchTest {
    static void main() {
      //switch는 조건을 쓰는 다른 방법
        String order = "아이스아메리카노";
      switch (order) {
          case "아이스아메리카노" :
              System.out.println("2000원 입니다.");
              break;
          case "프라프치노" :
              System.out.println("3500원 입니다.");;
              break;
          case "바닐라라데" :
              System.out.println("3800원 입니다.");;
              break;
          default:
              System.out.println("해당메뉴는 없습니다.");
      }
    }
}





