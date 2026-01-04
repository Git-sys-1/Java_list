package N25class;
class thredd1 extends Thread{
    public thredd1(String st){
      super(st);
    }
    public void run(){
        int i=54;

       while(i<500){
           System.out.println("Thankyou ------1"+this.getName());
           // System.out.println("thread --->  1");
           i++;

        }

    }
    }


class thredd2 extends Thread{
   public thredd2(String st){
        System.out.println(st);

    }
    public void run(){
        int i=0;
        while(i<500){
            System.out.println("thread -------------> 2");
        }

    }

}
public class n33_try_thread {
    public static void main(String[]args){
        thredd1 t1 = new thredd1("11");
        thredd1 t2 = new thredd1("2222"+Thread.MAX_PRIORITY);
        thredd1 t3 = new thredd1("3333");
        thredd1 t4 = new thredd1("44444");
        t1.start();
        t2.start();
        t1.setPriority(9);
        System.out.println(t1.getPriority());
        t3.start();
        t4.start();

    }

}
