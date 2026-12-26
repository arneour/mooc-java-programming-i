
import java.util.Scanner;

public class CheckingTheAge {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("How old are you?");
        int years = Integer.valueOf(scan.nextLine());
        if (years<0) {
            System.out.println("Impossible");
        } else if (years<121) {
            System.out.println("OK");
        } else if (years>20) {
            System.out.println("Impossible!");
        }

    }
}
