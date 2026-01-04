package java_prectice_Experiment;
class monkey{
    monkey(){
        System.out.println("ji");
    }
    monkey(int a){
        System.out.println("monkey");
    }
    void Bitting(){
        System.out.println("Biting.......");
    }
    void j(){
        System.out.println("Jumping");
    }
}
class human extends monkey{
    human(){
        System.out.println();
    }
    human(int a){
        super(45);
    System.out.println(a);
}
}
public class n_7_60_interface_abstract {
    public static void main(String[] args) {


        human h = new human(5);
        h.j();
        h.Bitting();
    }
}