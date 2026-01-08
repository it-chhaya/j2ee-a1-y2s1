package co.istad.generictype.oop;

import java.math.BigDecimal;

public class Teacher extends Person {
    private BigDecimal salary;

    public Teacher() {}

    public Teacher(String name, String gender, Integer age, BigDecimal salary) {
        super(name, gender, age);
        this.salary = salary;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }
}
