package N25class;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.*;
public class n44_95_HashSet {

    public static void main(String[] args) {

        HashSet<Integer> has = new HashSet<>();
        has.add(34);
        has.add(56);
        has.add(56);
        has.add(56);
        has.add(56);
        has.add(21);
        has.add(56);
        has.add(11);
        has.add(56);
        has.add(56);
        has.add(56);
        has.add(28);
        has.add(56);
        has.add(56);
        has.add(56);
        has.add(56);
        has.add(56);

       // has.clear();
        System.out.println(has+"nothing");
        System.out.println(has.size());
        System.out.println(has.contains(56));
        //------------------------------------------------------------------
        System.out.println("This is use for String Method");
        HashSet<String> hasB = new HashSet<>();
        hasB.add("guguguuu");
        hasB.add("guguguuu");
        hasB.add("gugugutu");
        hasB.add("ewe");
        System.out.println(hasB);
        ////-----------------------------------------
        HashSet<ArrayList> hasA = new HashSet<>();
        ArrayList<Integer> l1 = new ArrayList<>();
        ArrayList<Integer> l2 = new ArrayList<>();

        l1.add(3);
        l1.add(3);
        l1.add(3);
        l2.add(3);
        System.out.println(hasA.size());



    }
}
