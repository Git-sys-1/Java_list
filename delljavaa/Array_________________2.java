package delljavaa;
class in{
    String name;
    int roll;
    public in(){
        roll = 34;
        name="jhbgvh";
    }
    public void setName(String Name){
        name = Name;
    }
    public String getName(){
        return name;
    }
    public void setRoll(int Roll){
        roll=Roll;
    }
    public int getRoll(){
        return roll;
    }
}
public class Array_________________2 {
    public static void main(String []args){
        for(int i= 1;i<5;i++){
            for(int j=1;j<i;j++){
                System.out.print("*"+i);
            }
            System.out.println("* "+i);
        }
        in aa = new in();
        System.out.println();
       // in nikh =new in();
      //  nikhi.setName("Nikhil") ;
      //  System.out.println(nikhi.getName());*/

    }
}
