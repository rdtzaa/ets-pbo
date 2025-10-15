import java.util.*;
/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class Main {

    public static void main() {
        VendingMachine machine = new VendingMachine();
        Scanner input = new Scanner(System.in);
        String choice;

        do {
            machine.start();
            System.out.print("\nApakah Anda ingin melakukan transaksi lagi? (y/n): ");
            choice = input.next();
        } while (choice.equalsIgnoreCase("y"));
        
        machine.printAllTransactions();

        System.out.println("Terima kasih telah menggunakan mesin kami!");
        input.close();
    }
}