import java.util.*;
/**
 * Write a description of class VendingMachine here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VendingMachine
{
    private List<MenuItem> menuKopi;
    private MenuItem gula;
    private MenuItem susu;
    private Inventory inventory;
    private List<Transaction> translog;
    private Scanner input = new Scanner(System.in);
    private double userMoney;
    private double balance = 0;

    public VendingMachine()
    {
        this.inventory = new Inventory();
        this.translog = new ArrayList<>();
    }

    public void initMenu()
    {
        menuKopi = new ArrayList<MenuItem>();
        menuKopi.add(new MenuItem("Espresso", 7000));
        menuKopi.add(new MenuItem("Cappuccino", 10000));
        menuKopi.add(new MenuItem("Latte", 12000));
        menuKopi.add(new MenuItem("Mocha", 15000));
        menuKopi.add(new MenuItem("Americano", 8000));
        gula = new MenuItem("Gula Ekstra", 1000);
        susu = new MenuItem("Susu Ekstra", 2000);
    }

    public void start()
    {
        int choice;
        do
        {
            displayMenu();
            System.out.println("Pilih menu (0 untuk cek stock, -1 untuk keluar): ");
            choice = input.nextInt();
            if(choice == 0)
            {
                inventory.cekStock();
            }
            else if(choice > 0 && choice <= menuKopi.size())
            {
                MenuItem selectedItem = menuKopi.get(choice - 1);
                System.out.println("Apakah ingin menambahkan gula? (y/n): ");
                boolean addSugar = input.next().equalsIgnoreCase("y");
                System.out.println("Apakah ingin menambahkan susu? (y/n): ");
                boolean addMilk = input.next().equalsIgnoreCase("y");
                
                int stockStatus = inventory.buyItem(selectedItem.getMenuName(), addSugar, addMilk);
                if(stockStatus == 1)
                {
                    List<MenuItem> itemsBought = new ArrayList<>();
                    itemsBought.add(selectedItem);
                    double totalPrice = selectedItem.getPrice();
                    if(addSugar)
                    {
                        itemsBought.add(gula);
                        totalPrice += gula.getPrice();
                    }
                    if(addMilk)
                    {
                        itemsBought.add(susu);
                        totalPrice += susu.getPrice();
                    }
                    System.out.println("Berhasil membeli " + selectedItem.getMenuName());
                    System.out.println("Total Harga: Rp. " + totalPrice);
                    System.out.println("Masukkan Uang anda:");
                    balance = input.nextDouble();
                    userMoney += balance;
                    if(userMoney >= totalPrice)
                    {
                        double change = userMoney - totalPrice;
                        userMoney = userMoney - totalPrice;
                        System.out.println("Transaksi berhasil!");
                        Transaction transaction = new Transaction(itemsBought, totalPrice);
                        translog.add(transaction);
                        transaction.cetakStruk();
                        System.out.println("Sisa uang Anda: Rp. " + userMoney);

                    }
                    else
                    {
                        System.out.println("Uang Anda tidak cukup. Transaksi dibatalkan.");
                        // Restock 
                        inventory.buyItem(selectedItem.getMenuName(), false, false);
                        if(addSugar) inventory.buyItem("Gula", false, false);
                        if(addMilk) inventory.buyItem("Susu", false, false);
                    }
                }
                else
                {
                    System.out.println("Maaf, stok " + selectedItem.getMenuName() + " habis.");
                }
            }
            else if(choice != -1)
            {
                System.out.println("Pilihan tidak valid.");
            }
        } while(choice != -1);
        System.out.println("Terima kasih telah menggunakan Vending Machine.");
        System.out.println("Kembalian uang Anda: Rp. " + userMoney);
        System.out.println("Kopi anda akan segera dibuat.");
    }

    public void displayMenu()
    {
        initMenu();
        System.out.println("=== Menu Kopi ===");
        for(int i = 0; i < menuKopi.size(); i++)
        {
            System.out.println((i + 1) + ". " + menuKopi.get(i).displayMenu());
        }
        System.out.println("0. Cek Stock");
        System.out.println("-1. Keluar");
    }

    public void printAllTransactions()
    {
        System.out.println("=== Riwayat Transaksi ===");
        for(Transaction t : translog)
        {
            t.cetakStruk();
        }
    }

}