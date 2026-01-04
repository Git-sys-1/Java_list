package N25class;
class nThread extends Thread{
    public void run(){
        int i=0;
        while(i<20000){
            System.out.println("I am Thread From Thread :- 1");
            i++;
        }
    }
}
class sThread extends Thread{
    public void run(){
        int i=0;
        while(i<20000){
            System.out.println("I am Thread From Thread --> 2");
            i++;
        }
    }
}
public class n31_70_threads {
    public static void main(String[]args){
      nThread threads = new nThread();
        sThread threads2 = new sThread();
          threads2.start();
          threads.start();





    }
}
