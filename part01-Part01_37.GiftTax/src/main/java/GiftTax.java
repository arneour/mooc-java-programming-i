
import java.util.Scanner;

public class GiftTax {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Value of the gift?");
        int value = Integer.valueOf(scan.nextLine());
        if (value < 5000) {
            System.out.println("No tax!");
        } else if(value > 4999 && value < 25001 ) {
            double solve = 100+(value-5000)*0.08;
            System.out.println("Tax: " + solve);
        } else if(value > 24999 && value < 55001 ) {
            double solve = 1700+(value-25000)*0.10;
            System.out.println("Tax: " + solve);
        } else if(value > 54999 && value < 200001 ) {
            double solve = 4700+(value-55000)*0.12;
            System.out.println("Tax: " + solve);
        } else if(value > 199999 && value < 1000001 ) {
            double solve = 22100+(value-200000)*0.15;
            System.out.println("Tax: " + solve);
        } else if(value > 1000000 ) {
            double solve = 142100+(value-1000000)*0.17;
            System.out.println("Tax: " + solve);
        }
 
    }
}
