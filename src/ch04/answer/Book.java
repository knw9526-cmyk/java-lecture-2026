package ch04.answer;

public class Book {
    String title;
    String author;
    int price;

    Book() {

    }

    Book(String title, String author) {
        this.title = title;
        this.author =  author;
        price = 50000;
    }

    Book(String title, String author, int price ) {
        this.title = title;
        this.author =  author;
        this.price = price;
    }

    void showInfo() {
        System.out.println("제목 : " + title + "/작가 : " + author + "/ 가격 : " + price);
    }
}
