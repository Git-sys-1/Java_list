package N25class;
class phone{
    public void greet(){
        System.out.println("this is your New-- Phone--");
    }
    public void music(){
        System.out.println("Your PHone is Ringing");
    }

  //  public void battery() {
//    }
}
class SmartPhone extends phone{
    public void greet(){
        System.out.println("Your smartphone IS Ringing");
    }
    public void battery(){
        System.out.println("Its Battery IS NOt Bartter than The Phone");
    }
}
public class n25_Dynamic_Method {
    public static void main (String[]args){
        //Reference point = object;
        SmartPhone lavaa = new SmartPhone();//instantiating a new smartphone object
        phone lava = new SmartPhone();
        lava.greet();
        //lava.battery(); //its not working until unless you define the child(smartphonr) method in parent(phone)class
    }
}
