package java_prectice_Experiment;

import java.util.Scanner;

public class n4_pr_Array_25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ar = new int[5];
        System.out.println("Eneter your five Number");

        int min;
        for(min = 0; min < ar.length; min++) {
            ar[min] = sc.nextInt();
        }

        min = ar[0];

        for(int i = 1; i < ar.length; ++i) {
            if (ar[i] < min) {
                min = ar[i];
            }
        }

        System.out.println("Smallest NUmber Is :" + min);
        int[] a = {8, 2, 3, 4, 5, 6};
        int j = a.length;
    //    int[] var6 = a;
    //    int var7 = a.length;

        for(int i = 0; i < j; i++) {
            int e = a[i];
            if (e < j) {
                j = e;
            }
        }
        System.out.println(j);
        int []q= {23,3,45,34,564,56,89};
      int max=0;  int minn=0;
      for (int i = 0 ; i <q.length;i++){
          if(q[i]>max){
              max = q[i];
          }else if (q[i]<minn){
              minn = q[i];
          }

      }
        System.out.println("your maximum number is :"+max+"\n Your minimum Number is :"+min);
    }
}


