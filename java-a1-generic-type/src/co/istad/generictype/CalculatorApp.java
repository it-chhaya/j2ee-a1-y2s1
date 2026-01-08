package co.istad.generictype;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CalculatorApp {

    private static void print(List<? super Integer> list) {
        list.forEach(obj -> System.out.println(obj));
    }

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(1);
        print(numbers);

//        Calculator<Integer, Integer> cal = new Calculator<>();
//        cal.setValue1(24);
//        cal.setValue2(0);
//
//        Scanner scanner = new Scanner(System.in);
//
//        do {
//            System.out.print("Enter operator: ");
//            String op = scanner.nextLine();
//
//            Integer result = switch (op) {
//                case "+" -> cal.getValue1() + cal.getValue2();
//                case "-" -> cal.getValue1() - cal.getValue2();
//                case "*" -> cal.getValue1() * cal.getValue2();
//                case "/" -> {
//                    if (cal.getValue2() != 0) {
//                        yield cal.getValue1() / cal.getValue2();
//                    } else {
//                        System.out.println("Divide by zero");
//                        throw new ArithmeticException("Divide by zero");
//                    }
//                }
//                default -> throw new IllegalStateException("Invalid operator..!");
//            };
//
//            System.out.println("Result: " + result);
//        } while(true);
    }
}
