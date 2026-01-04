package A_Simple_Project;
class monkey{
    public void jump(){
        System.out.println("monkey jump treeto tree");
    }
    public void bite(){
        System.out.println("monkey biting");

    }
}
interface  basicAimals{
    public void eat();
    void step();
}
class human extends monkey implements basicAimals{
    @Override
    public void jump() {
        System.out.println("human jump");
    }

    @Override
    public void bite() {
        System.out.println("humans bite everyone but not by their teeth");

    }

    @Override
    public void eat() {
        System.out.println("human is veg and non-veg both");

    }

    @Override
    public void step() {

    }
}
interface tvRemote{
    void range();
    void buttons();
}
interface smartRemote extends tvRemote{
    @Override
    void buttons();

    @Override
    void range();
}
public class PRECTICEE {
    public static void main (String[]args){
        human insan = new human();
        //demonstrate int polymorphous
        monkey humans = new human();
        //humans.eat();
        humans.bite();
    }
}
