package N25class;

import java.util.*;

public class n42_92_LIMKEDLIST {
    public static void main(String[] args){
        LinkedList<Integer> l1 = new LinkedList<>();
        LinkedList<Integer> l2 = new LinkedList<>();

        l1.add(5);
        l1.add(12);
        l1.add(3);
        l1.add(4);
        l1.add(0,20000);
       l1.add(0,1);
        l2.add(12);
        l2.add(23);
        l2.add(45);
        //l1.addFirst(34);
        l1.addAll(l2);
        l1.set(1,300);
        //l1.clear();
        // l1.addAll(0,l2);
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(l1.contains(n));
        System.out.println(l1.indexOf(5)+"iska means ye konsi index mex me ata hay 5 second number me atta hay");
        System.out.println(l1.lastIndexOf(12)+"of");

        for(int i = 0;i< l1.size();i++){
            System.out.print(l1.get(i));
            System.out.print(", ");
        }
        System.out.println();
//using date class
        Date d = new Date();
        System.out.println(d);
        System.out.println(d.getTime()+ " ="+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds());

        Calendar c = Calendar.getInstance();
        System.out.println(c.getTime()+":  "+c.get(Calendar.HOUR_OF_DAY)+":"+c.get(Calendar.MINUTE)+":"+c.get(Calendar.SECOND));
    }
}


