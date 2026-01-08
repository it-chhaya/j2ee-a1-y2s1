package co.istad.generictype;

public class GenericTypeDemo {

    private static <U,V> void print(U data, V data2) {
        System.out.println("Data is " + data);
        System.out.println("Data2 is " + data2);
    }

    public static void main(String[] args) {

        print("Hello World", "Java");
        print(123, 2);
        print(3.24,2);
        print(true,false);
        print('H', "Test");

        /*Box<String, Double> box = new Box<>();
        box.setContent("PI");
        box.setSecondaryContent(3.14);

        System.out.println(box.getContent());
        System.out.println(box.getSecondaryContent());

        Box<Integer, Boolean> box2 = new Box<>();
        box2.setContent(1);
        box2.setSecondaryContent(true);

        System.out.println(box2.getContent());
        System.out.println(box2.getSecondaryContent());*/

    }
}
