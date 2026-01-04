package javagroup;
class Employ{
   private int id ;
    private String name;
    public String getname(){
        return name;
    }
    public void setName(String n){
        name = n;
    }
    public void setId(int i){
        id = i;
    }
public int getId(){
        return id;
}
}

public class n18_access_modif_constructor_40 {

    public static void main(String [] args){
    Employ Abhi = new Employ();
    Abhi.setName("Nikhil");
        System.out.println(Abhi.getname());
    }

}
