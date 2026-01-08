package co.istad.generictype.oop;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SchoolApp {
    public static void main(String[] args) {
        School<Person> school = new School<>();

        List<Person> people = new ArrayList<>();
        people.add(new Student("Dara", "Male", 25, 90.95));
        people.add(new Student("Kanha", "Female", 26, 99.95));
        people.add(new Teacher("Tola", "Male", 25, BigDecimal.valueOf(1500)));
        people.add(new Teacher("Vicheka", "Male", 25, BigDecimal.valueOf(1500)));

        school.setDataset(people);

        school.getDataset().forEach(obj -> {
            System.out.println("Name: " + obj.getName());
            System.out.println("Gender: " + obj.getGender());
            System.out.println("Age: " + obj.getAge());

            if (obj instanceof Student student)
                System.out.println("Score: " + student.getScore());
            else if (obj instanceof Teacher teacher)
                System.out.println("Salary: " + teacher.getSalary());

            System.out.println("------------------------");
        });
    }
}
