package N25class;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
class MyGenries<T1 , T2> {
    int var;
    private T1 t1;
    private T2 t2;

    public T2 getT2() {
        return t2;
    }

    public void setT2(T2 t2) {
        this.t2 = t2;
    }

    public T1 getT1() {
        return t1;
    }

    public void setT1(T1 t1) {
        this.t1 = t1;
    }

    public int getVar() {
        return var;
    }

    public void setVar(int var) {
        this.var = var;
    }

    public MyGenries(int var, T1 t1, T2 t2) {
        this.var = var;
        this.t1 = t1;
        this.t2 = t2;
    }


}

public class n52_110_genries {
    public static void main(String[]args){
       /* ArrayList us = new ArrayList<>();
        ArrayDeque us1 = new ArrayDeque();
        us.add(23);
        us.add(23);
        us.add(23);
        us.add(23);
        us.add("hello");
        us.add(45.5);
        System.out.println(us);
        int s = (int)us.get(2);
        us1.add(34);
        us1.add(34);
        us1.add(34);
        us1.add(34);

        System.out.println(us1);*/
        //Making An Object
        MyGenries<String,Integer > genries = new MyGenries<>(56,"String",56);//giving number"56" and String"String" is called Instances
        MyGenries<String,Integer > genries2 = new MyGenries<>(45,"kl",67);//giving number"56" and String"String" is called Instances
       genries.setT1("dfr");
       genries2.setVar(43);
        String str =  genries.getT1();
       System.out.println(str);
        Integer g1 = genries2.getT2();
        System.out.println(genries2);
        System.out.println(genries2);

    }
}
