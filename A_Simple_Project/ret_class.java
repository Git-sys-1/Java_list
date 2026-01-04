package A_Simple_Project;
class ac{
    private int id;
    private String name;
    public int getId(){
    return  id;
    }
    public void setid(int id){
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;

    }
    public ac(int id,String name){
        this.id= id;
        this.name=name;
    }
    public ac(){
        id = 45;
        name= "nikhil";
        System.out.println(id+"  name ="+name);
    }
}
public class ret_class {
    public static void main(String []args){
        ac mi = new ac();
        mi.setid(34);
        mi.setName("Bp");
        System.out.println(mi.getId());
        System.out.println(mi.getName());
    }
}
