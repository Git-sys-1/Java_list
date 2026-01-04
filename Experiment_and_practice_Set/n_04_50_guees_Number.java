package Experiment_and_practice_Set;

import java.util.Random;
import java.util.Scanner;

class Game1{
    Scanner sc = new Scanner(System.in);
    int Number;
    int iscorrectNumber;
    int numberOfGusses=0;
    int InputNumber;
    String str = sc.nextLine();
    //made  constructor
     Game1(){
        Random Rand =new Random();
        this.Number = Rand.nextInt(100);
    }
    public int getNumberOfGusses() {
        return numberOfGusses;
    }
    public void setNumberOfGusses(int numberOfGusses) {
        this.numberOfGusses = numberOfGusses;

    }
    void  takeuserInput(){
        System.out.println("Guess The Number");
        Scanner sc = new Scanner(System.in);
        InputNumber = sc.nextInt();
     //   return UserInput; //if use int
    }
    boolean iscorrectNumb() {
        numberOfGusses++;
        if (InputNumber== Number) {


            System.out.format("Yes You Gussed It Right :- %d  It Was\n You guessed in it :- %d attempt",Number,numberOfGusses );
            return true;
        }
        else if (InputNumber< Number) {
            System.out.println("You Chosen less NUmber");
        }
        else if (InputNumber > Number) {
            System.out.println("You Chosen Big Nummber");
        }



        return false;
        // return iscorrectNumber;
    }
}
public class n_04_50_guees_Number {
    public static void main(String[] args) {
        Game1 x = new Game1();
        boolean b = false;
        while(!b){
            x.takeuserInput();
            b = x.iscorrectNumb();
            System.out.println(b);
        }
    }
}
