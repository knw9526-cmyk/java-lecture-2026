package ch04;
//Book class를 만들어 봅시다.
//author와 title을 속성 가진다
//생성자 함수는 2개 만드세요
//제목만 가지는 생성자
//제목 작가 둘다 가지는 생성자
public class Book {
    String title;
    String author;

    //this는 class 자신을 가리킨다
    //주로 멤버 변수에 접근할때 쓴다
    //생략이 가능하다
    Book() {

    }

    Book(String title) {
        this.title = title;
        this.author = "작자미상";
    }

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }


    void showInfo() {
        System.out.println("제목: " + title + ", 작가: " + author);
    }
}
