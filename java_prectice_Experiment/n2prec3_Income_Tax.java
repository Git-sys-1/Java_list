package java_prectice_Experiment;

import java.util.Scanner;

public class n2prec3_Income_Tax {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float tax = 0.0F;
        float income = sc.nextFloat();
        if (2.5F >= income) {
            tax += 0.0F;
            System.out.println("no tax :you are tax free " + tax);
        } else if (income > 2.5F && income <= 5.0F) {
            tax += 0.05F * (income - 2.5F);
            System.out.println("tax free income");
            System.out.println(tax);
        } else if (income > 5.0F && income <= 10.0F) {
            tax += 0.125F;
            tax += 0.2F * (income - 5.0F);
            System.out.println(tax);
        } else {
            System.out.println("kk");
        }

    }
}

