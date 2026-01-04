package A_Simple_Project;
class threade extends Thread {
    public void run() {
        int i = 0;
        while (i < 200) {
            System.out.println("Thread-1");
            i++;
        }
    }
}
class threadee2 extends Thread{
    public void run() {
        int i = 0;
    while(i<200){
        System.out.println("Thread - ---------------2");
        i++;
    }
    }
}
public class Threadss {
    public static void main (String []args){
        threade threade = new threade();
        threadee2 threade1 = new threadee2();
        Thread gun2= new Thread(threade1);
        Thread gun = new Thread(threade);
        threade.start();
        threade1.start();
    }
}
