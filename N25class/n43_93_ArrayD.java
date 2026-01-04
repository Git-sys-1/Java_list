package N25class;

import java.util.ArrayDeque;

public class n43_93_ArrayD {
    public static void main(String[]args){
        ArrayDeque<Integer> a = new ArrayDeque<>();
        a.add(23);
        a.add(5);
        a.add(578);
        a.add(45);
     //   a.addFirst(90000);
        a.removeFirst();
       // a.addFirst(3);
        System.out.println(a.getFirst());
        System.out.println(a.getLast());

    }
}
