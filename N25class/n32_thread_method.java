package N25class;
class myThre extends Thread{
    public myThre(String name){
        super(name);

    }
    public void run(){
        int i = 34;
        System.out.println("Thank You");
        System.out.println("i Am a run Thread");
    }
}
public class n32_thread_method {
    public static void main(String[]args){
        myThre t1 = new myThre("Nikhil");
        System.out.println("my Id is"+t1.getId());
        t1.start();
        myThre t2 = new myThre("Harsh");
        System.out.println("my Id is"+t2.getName()+" "+t2.getId());
        t2.start();

    }
}
