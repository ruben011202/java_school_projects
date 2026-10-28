import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("think of a number between 1 and 1000000+!");
        System.out.println("press enter key to continue!");
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();
        guess(scanner);       
    }
    static void guess(Scanner scn){
        guess(1000000,1, scn);
    }
    static void guess (int h , int l, Scanner scn){
        if(h == l){
            System.out.println("your number must be: "+ h);
            return;
        }
    if (l == 1000000){
            System.out.println("your number must be: "+ l);
            return;
    }
    if (h==1){
        System.out.println("Your number must be 1");
    }

        if(h<l){
            System.out.println("Something went wrong!!!");
            return;
        }
        System.out.println("Is your number :" + (h+l)/2);
        System.out.println("Enter \"h\" if is higher or \"l\" is its lower or \"r\" if i guessed right, then press enter");
        String st = formatEnf(scn);
        if (st.equals("l")){
            guess(((h+l)/2)-1,l,scn);
        }
        if (st.equals("h")){
            guess(h,((h+l)/2)+1,scn);
        }
        if (st.equals("r")){
            System.out.println("Eureka!!!");
        }
    }
    static String formatEnf(Scanner scn){
         scn = new Scanner(System.in);
         String st = scn.next();
        if (!st.equals("l") && !st.equals("h") && !st.equals("r")){
            System.out.println("Only l or h or r!!!!!!"); 
            st = formatEnf(scn);
        }
        return st;
    }
}
