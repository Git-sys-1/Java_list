package delljavaa;

import java.util.Scanner;

class Library1 {
    int userInput=0;
    int a = 11;
    String[] books = new String[a];

    void bookss() {
        books[1] = " - 1 java";
        books[2] = " - 2 C++";
        books[3] = " - 3 c programing";
        books[4] = " -4 pytho";
        books[5] = "  5 Dart  -";
        books[6] = " - 6 javaScript  ";
        books[7] = "- 7 HTML  ";
        books[8] = "-  8 Css  ";
        books[9] = "-  9 Php  ";
        books[10]="  10 -kotlin  - ";
        System.out.println("AvailableBooks ");
        for (String oe : books) {

            System.out.println(oe);

        }

        Scanner sc = new Scanner(System.in);
        userInput = sc.nextInt();
        if(userInput<=10){
            System.out.println(books[userInput]);
        }
        else{
            System.out.println("wrong Input");
        }


        System.out.println("Availale book now" );
        for (int i = 0; i <= books.length; i++) {
            //    books[i]= sc.nextInt();

            for (String e : books) {

                if (  books[userInput]==books[i]) {

                    continue;

                }

                System.out.println(books[i]);
                i++;


            }


        }

       /* int AddBook;
        int issueBook;
        int returnBook;
        int showavailableabook;
        void avbook () {

        }
        Library1(int a) {
            Scanner sc = new Scanner(System.in);
            int[] totalBook = new int[20];
            int l = sc.nextInt();
            int[] numofBook = new int[l];

*/
        }
    }

    public class My_library {
        public static void main(String[] args) {
            Library1 jnpn = new Library1();
            //  Library1.bookss();
            jnpn.bookss();
        }

}
