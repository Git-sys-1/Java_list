package N25class;
@FunctionalInterface
interface lamda{
    void lamda1();
    //void lamda2();
}
interface lam{
    void lamda2(int a);
}
class maath implements lamda{
    public void lamda1(){
        System.out.println("i am a lamda class");
}
}
//for anonymous class
interface annoDemo{
    public void inter();
    void inter2();
}
class Annony implements annoDemo{
    public void inter(){
        System.out.println("i am meth 1");
    }
    public void inter2(){
        System.out.println("i am meth 2");
    }
}
public class n51_109_Annomusclass_Lamda {
    public static void main(String[]args){
    /*    Annony obj = new Annony();
        obj.inter();
        // Anonymous class
        annoDemo obj2 = new annoDemo() {
            @Override
            public void inter() {
                System.out.println("i am method 1 of Anonymous class");
            }

            @Override
            public void inter2() {
                System.out.println("I am Method 2");

            }
        };
        obj2.inter();*/
        // lambda expiration
        lamda obj3 = ()->{
            System.out.println("i am method of lambda expiration");
        };
        obj3.lamda1();
        lam obj4 = (a)->{
            System.out.println("i am method of lambda expiration"+a);
        };
        obj4.lamda2(67);
    }
}
