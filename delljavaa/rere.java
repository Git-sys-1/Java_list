package delljavaa;

import java.util.Scanner;

public class rere {
    class ni{
        int salary;
        String n;
        public int Asalary(){
            return salary;
        }
    }

    public static void main(String[] args) {
        int sum =0 ;
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int[] m = new int[a];
        int l = m.length;

        for (int i = 0; i < m.length; i++) {
                m[i] = sc.nextInt();
            sum = sum+m[i];
            }
        for( int e: m) {
            System.out.println(e);
        }


    }

        }

