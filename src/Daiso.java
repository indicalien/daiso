import java.text.NumberFormat;
import java.util.Scanner;

public class Daiso {
    public static void main(String[] args) {
       double purchaseAmt = 0.00;
       double paymentAmt = 0.00;
       Changer ch;

       final double TOLERANCE = 0.001;
       Scanner scan = new Scanner(System.in);
       NumberFormat moneyFormat = NumberFormat.getCurrencyInstance();

        System.out.print("Insert the purchase amount: ");
        purchaseAmt = scan.nextDouble();
        System.out.print("Insert payment amount: ");
        paymentAmt = scan.nextDouble();

        while(paymentAmt < purchaseAmt)
        {
            System.out.println("That's not enough money, try again");
            System.out.print("Insert payment amount: ");

            paymentAmt = scan.nextDouble();

        }

        ch = new Changer(purchaseAmt, paymentAmt, TOLERANCE);

        System.out.print("Your change is: ");
        System.out.println(moneyFormat.format(paymentAmt-purchaseAmt));
        System.out.println("That's: ");
        ch.printChange();
    }
}
