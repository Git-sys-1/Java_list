package A_MyPackage;
class MyConstructor{
    int id;
    String name;
    MyConstructor(int id,String name){
        System.out.println(id+" "+ name);
    }
    MyConstructor(){
        System.out.println("jji");
    }
}

public class n4_class_Constructor {
    public static void main(String[] args) {
        MyConstructor cons = new MyConstructor();
        cons.id=78;
        cons.name= "grfhgvr";
        System.out.println(cons.id+cons.name);
    }


}
