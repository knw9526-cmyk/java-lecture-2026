package ch04.answer;

public class PersonTest {
    static void main() {
        Person p01 = new Person();
        p01.name = "손흥민";
        p01.age = 35;
        p01.showInfo();

        Person p02 = new Person();
        p02.name = "이강인";
        p02.age = 26;
        p02.showInfo();

        Person p03 = new Person();
        p03.name = "김민재";
        p03.age = 30;
        p03.showInfo();
    }
}