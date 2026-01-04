package N25class;
class try1 extends Thread{
        public void run(){
            int i = 0;
            while(true) {
                System.out.println("i am a  firsst - 1 class Thread");
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            }

        }
}
class try2 extends Thread{
    public void run(){
        int i =0;
        while(i<9000) {
            System.out.println("I am a Second -1 class ------>            2");

        }
    }
}
public class n34_try_thread {
    public static void main(String[]args){
        try1 n = new try1();
        try2 n2 = new try2();
        n.start();
      /*  try{
            n.join();
        }catch (Exception e){
            System.out.println(e);
        }*/
        n2.start();
    }
}
