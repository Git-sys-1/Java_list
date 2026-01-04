package Experiment_and_practice_Set;
interface lastprec {
    void meth1();
    void meth3();
}
@FunctionalInterface
interface lastprec1 {
    void meth2();
}

public class n_37_113_javadoc_Ano {
    public static void main(String[] args) {
        lastprec pre = new lastprec() {
            @Override
            public void meth1() {
                System.out.println("hello");
            }     public void meth3() {
                System.out.println("hello");
            }
        };
        lastprec1 p1 = ()-> System.out.println("hello0000000000000000");

        pre.meth1();
        pre.meth3();
        p1.meth2();
    }
}
