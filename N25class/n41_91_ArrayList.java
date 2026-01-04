package N25class;
import java.util.*;
public class n41_91_ArrayList {
    public static void main(String []args){
       ArrayList<Integer> l1 = new ArrayList<>();
       ArrayList<Integer> l2 = new ArrayList<>(7);

        l1.add(5);
        l1.add(2);
        l1.add(3);
        l1.add(4);
        l1.add(0,2);
        l1.add(0,1);
        l2.add(12);
        l2.add(23);
        l2.add(45);
        l1.addAll(l2);
        //l1.clear();
       // l1.addAll(0,l2);
        System.out.println();
        System.out.println(l1.indexOf(5));
        System.out.println(l1.lastIndexOf(45));

       // l1.set(1,34);

       for(int i = 0;i< l1.size();i++){
            System.out.print(l1.get(i));
           System.out.print(", ");
        }
        for(int e:l1){
            System.out.println(e);
        }

    }
}
