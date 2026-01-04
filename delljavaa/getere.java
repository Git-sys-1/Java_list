package delljavaa;
class jam {
    private int id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name;
    public void setId(int ID){
        id = ID;
    }
    public int getId(){
        return id;
    }
}
public class getere {
    public static void main(String []args) {
        jam j= new jam();
        j.setId(45);
    }
    }

