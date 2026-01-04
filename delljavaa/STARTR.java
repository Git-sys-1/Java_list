package delljavaa;
class nik{
    String name;
    int classs;
    public String getName(){
        return name;
    }

    public void setName(String Name){
        name = Name;
    }

    public void setClasss(int Classs){
        classs=Classs;
    }
    public int getClasss(){
        return classs;
    }
}

public class STARTR {
    public static void main(String[] args) {
        nik Nikhil = new nik();
        Nikhil.setName("fefffef");
        System.out.println(Nikhil.getName());
        Nikhil.setClasss(3);
        System.out.println(Nikhil.getClasss());
    }
}



























