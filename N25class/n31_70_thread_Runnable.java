package N25class;
class myThread_1 implements Runnable{
    public void run() {
        int i = 0;
        while (i < 2000) {
            System.out.println("I am Thred 1 of runnable Mehtod 1");
            i++;
        }
    }
}
class myThread_2 implements Runnable{
    public void run(){
        int i = 0;
        while(i<2000){
            System.out.println("I am Thred 2of runnable Mehtod -->   2");
            i++;
        }
    }
}
public class n31_70_thread_Runnable {
    public static void main(String[]args){
         myThread_1 bullet1 = new myThread_1();
         Thread gun1 = new Thread(bullet1);
         myThread_2 bullet2 = new myThread_2();
         Thread gun2 = new Thread(bullet2);
        // bullet1.run();
         gun1.start();
         //bullet2.run();
         gun2.start();

    }
}
