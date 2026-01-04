package A_MyPackage;

import java.util.ArrayList;

public class java8 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("A");
        names.add("b");
        names.add("c");
        names.add("d");
        names.add("g");
        names.add("h");
        names.forEach(System.out::println);
    }
}
