package delljavaa;

class Baede{
    int a= 342;
   private String name;
    public String setNAme(){
        return name;
    }
    public void print(String name ){
        this.name=name;}
   Baede(){
        System.out.println("hell45o");
    }
        }
        class de2 extends Baede{
    de2() {
        System.out.println("hh");
    }
        }
        class de extends Baede{
    de(){
        System.out.println("hi");
    }
        }
        class Derivebaede extends Baede{
    Derivebaede(int c, int b){

        System.out.println("hello"+a+b);
            }
//            public String setNAme(){
//                return name;
//            }
public void print(String name ){
     //   this.name=name;
    System.out.println(a);
    System.out.println(name);
}
        }
public class class_Prectice1_Extends {
    public static void main(String[]args){
        Derivebaede de = new Derivebaede(34,34);
        de.print("fg");

    }
}
