package ch05.answer.em;

public class Manager extends Employee {
    int bonus;

    @Override
    void showSalary() {
        System.out.println("총 급여: " + (salary + bonus));
    }
}