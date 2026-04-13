package ch04;

public class CatTest {
    static void main() {
       Cat cat01 = new Cat();
       cat01.name = "춘봉이";
       cat01.age = 10;

       Cat cat02 = new Cat();
        cat01.name = "칠복이";
        cat01.age =  4;

        Cat cat03 = cat01;


        Cat [] cats = new Cat[2];
        cats[0] = cat01;
        cats[1] = cat02;
        for(int i = 0; i < cats.length; i++){
            System.out.println(cats[i].name);
            System.out.println(cats[i].age);
        }
    }
}
