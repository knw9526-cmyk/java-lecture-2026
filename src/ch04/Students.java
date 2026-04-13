package ch04;

public class Students {
    String name;
    int kor;
    int eng;
    int math;

    public Students() {
    }

    public Students(String name) {
        this.name = name;
    }

    public Students(String name, int kor, int eng, int math) {
        this.name = name;
        this.kor = kor;
        this.eng = eng;
        this.math = math;
    }

    int getTotal() {
        return kor+eng+math;
    }
    double getAverage() {
        return (int)(getTotal()/3.0*100) / 100.0;
    }
}





