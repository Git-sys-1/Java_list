package N25class;
interface scClass {
    void sClass(int c);

    void Start(int y);
}
interface TotalStudent extends scClass{
    void numberOfStudent(int s);
    void numberOFgirls(int g);
        }
        class schoolK implements TotalStudent{
    public void sClass(int c){
        System.out.println(" Class For HIger in School -: "+c+"th");
    }
    public void Start(int y){
        System.out.println("This School establish in - "+y);
    }
    int s;
    public void numberOfStudent(int s){
        this.s=s;
        System.out.println("Total NUmber Of Students :"+s);
    }
    int g;
    public void numberOFgirls(int g){
        this.g=g;
        System.out.println("Total Number of Boys Is :"+s);
        System.out.println("Total NUmber Of Girls"+g);
    }
    void nub(){
        System.out.println(s-g);
    }

        }
public class n29_intertance_Interface {
    public static void main(String[] args) {
        scClass n = new schoolK();
        n.sClass(45);
        n.Start(1990);
         //  n.numberOFgirls(1400);
      schoolK jnpn=  new schoolK();
        jnpn.sClass(12);
        jnpn.Start(1990);
        jnpn.numberOFgirls(1400);
        jnpn.numberOfStudent(3000);
        jnpn.nub();

    }
}
