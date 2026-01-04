package javagroup;

import org.w3c.dom.ls.LSOutput;

import javax.crypto.spec.PSource;

class Base2 {
    int b;

//    public void a(int b) {
//        this.b = b;
//    }
//
//}/*
   public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }
public  Base2(){
    System.out.println("hello");
}
    Base2(int a){
       System.out.println("i am a first class");
        b = a;
    }
        }
  class be extends Base2{
    int aa;
  }
  class derip extends  Derive{
derip(){
    super(54,45);
    System.out.println("");
}
  }
  class derivw extends Base2{
int p;
      derivw(int a,int p) {
         super(a);
          System.out.println("hi i|||| am a second derive class"+p+a);
      }
  }
  class v extends Base{
    v(){
        System.out.println(x+"hi");
    }
  }
  class derr extends  derivw{
      derr(int a,int p) {
          super(a,p);
          System.out.println("I am third Class");
      }
  }
//how to go another class project in to this clas
/* class second extends Base{
    int a =34;
    second(int x,int a){
        super(5);
        System.out.println("hello \n Your X VAlue From another Class"+x+"VAlue of a"+a);
    }
}   */

public class n24_47_super_this_use {
    public static void main(String[] args) {
       Base2 z= new Base2();


              //System.out.println(z.getB());
       // second q= new second(3,3);
       derr az = new derr(89,34);
v bv = new v();





    }
}
