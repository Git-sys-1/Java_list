package delljavaa;
import java.io.*;
import java.util.*;

class CollectionObjectStorage {

    public static void main(String[] args) {
        // Instantiate an object of HashSet
        HashSet<ArrayList> set = new HashSet<>(15,0.5f);

        // create ArrayList list1
        ArrayList<Integer> list1 = new ArrayList<>();

        // create ArrayList list2
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list4 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();

        // Add elements using add method
        list1.add(1);
        list1.add(1);
        list2.add(1);
        list2.add(3);
        list2.add(3);
        list4.add(33);
        list3.add(3);


        // print the set size to understand the
        // internal storage of ArrayList in Set
        System.out.println(list1.size());
    }
}/*
public class hashSet_95 {
    public static void main(String[] args) {

        System.out.println(System.currentTimeMillis());
        CollectionObjectStorage a= new CollectionObjectStorage();
        System.out.println();

    }
    // Java program to illustrate the concept
// of Collection objects storage in a HashSet



}*/
