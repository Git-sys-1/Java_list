package A_MyPackage;
class table{
}
public class star_printing {
    public static void star(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i + 1; j++) {
                System.out.print("*");
//System.out.print("    *");

            }
            System.out.println(" ");

            // System.out.println();
        }

        if (n > 0) {
            for (int k = n + 1; k > 0; k--) {
                for (int j = k; j > 0; j--) {
                    System.out.print("*    ");

                }
                System.out.println("*");
            }
            //
        }
        // System.out.println();
        System.out.println();
    }



   /* static void reverse(int n1){
        if(n1>0) {
            for (int i = n1; i > 0; i--) {
                for (int j = i; j > 0; j--) {
                    System.out.print("    *");
                }
                System.out.println();
            }
        }
    }*/

    public static void main(String[] args) {
        star(6);
      //  reverse(6);
    }
}

