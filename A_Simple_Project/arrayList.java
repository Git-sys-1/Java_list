package A_Simple_Project;

import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Integer> la =new ArrayList<>(10);
        la.add(23);
        la.add(23);
        la.add(23);
        la.add(23);
        la.add(23);
        la.add(23);
        la.add(23);
        la.add(23);
        la.add(23);
        la.add(23);
        la.add(23);
        la.add(23);
        //int i;
        for (int i=0;i<la.size();i++){
            System.out.print(la.get(i));
            System.out.print(", ");

        } for (int i=0;i<la.size();i++){
            System.out.print(la.get(i));
            System.out.println(", ");
          /*  for (int j= la.size();j<=i;j++){
                System.out.print(la.get(j));
           //     System.out.print("             , ");*/

            }

        for(int e:la){
            System.out.println(e);


        }


    }
}
