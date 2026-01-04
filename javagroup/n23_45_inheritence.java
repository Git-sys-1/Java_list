package javagroup;

import org.w3c.dom.ls.LSOutput;

class Base{
    int x;

  /*  public int getX() {
        return x;
    }

    public void setX(int x) {
        System.out.println(" I am setter");
        this.x = x;
    }*/
     Base(){
        System.out.println("I am a Base Constructor");
    }
   Base(int x){
        System.out.println("this is a x value"+x);
    }
    void a(){
        System.out.println("from the Base class");
    }
}


class Derive extends Base{
    int y= 34;
    Derive(){
        super(34);
        System.out.println("hello i am a Derive Constructor"+x);
    }

   Derive(int x , int y) {


        System.out.println("your value of y is " + y +"   value of x is : "+ x);
    }

       Derive(int x){
    System.out.println("I am a Derived Constructor----------------"+x);
}

 /*   public int getY() {
        System.out.println();
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }*/
    }
class    baby extends Derive{
    baby(){
        System.out.println("I am a baby Constructor");
    }
    baby(int x,int y,int z){
        super(x,y);
        System.out.println("I Am Child of Derive");
        System.out.println("your value of y is " + y +"   value of x is : "+ x+"The valur of z Is :"+z);
    }
}


public class n23_45_inheritence {

    public static void main(String[] args) {
 //parent-1
      //  Base aa = new Base();
 //parent=2
       //  Derive b= new Derive(4); // its call --- Derive(int x)
       // Derive b= new Derive(); // its call --- Derive()
        Derive b= new Derive(43,45); // its call --- Derive(int x, int y)
        // aa.getX();
        // System.out.println();
        // a.x=23;
        // a.setX(56);
        // System.out.println(a.getX());
        //Derive a = new Derive(3,23);
//parent = 3
//        baby aaa= new baby();
//        aaa.a();
//        System.out.println();
//      // baby aaa= new baby(4,3,8);




    }
}
