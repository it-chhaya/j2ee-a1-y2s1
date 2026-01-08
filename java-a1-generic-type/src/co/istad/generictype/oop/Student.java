package co.istad.generictype.oop;

public class Student extends Person {
    private Double score;

    public Student() {}

    public Student(String name, String gender, Integer age, Double score) {
        super(name, gender, age);
        this.score = score;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }
}
