package A_MyPackage;

class parents{
   parents(int a, int b){
       System.out.println("parents(int x , int b) used constructor"+ a +"-"+b);
    }
    parents(){
        System.out.println("parents() used constructor");
    }
    parents(int a){
        System.out.println("parents(int x) used constructor"+ a);
    }
    void m1(){
        System.out.println("hiiiiiiiiiiiiiii");
    }
}
class Child extends parents{

    Child(int a, int b) {
        super(a, b);
    }
   Child(){
        System.out.println("jooop");
    }
    Child(int a){
        super(a);
        System.out.println("Child class use super method"+a);
    }
    @Override
    void m1(){
        System.out.println("hi");
    }
}
public class n6_class_inheritence {

        public static void main(String[]args){
            System.out.println("Enter two number");
         //   parents c = new Child(45,5);
        // parents c1 = new parents();
//With method overloading, multiple methods can have the same name with different parameters:--- overloading

         Child c1 = new Child();// its call --- Child()
            Child c = new Child(34);// its call --- Child(int x)
         Child c2 = new Child(34,45); // its call --- Child(int x, int y)
        // c2.m1();
           // c1.m1();













        }

}
