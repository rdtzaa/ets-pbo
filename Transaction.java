import java.util.List;

/**
 * Write a description of class Transaction here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Transaction
{
    private List<MenuItem> items;
    private double price;
    private int balance;

    public Transaction(List<MenuItem> items, double price)
    {
        this.items = items;
        this.price = price;
    }

    public void cetakStruk()
    {
        System.out.println("=== Struk Pembelian ===");
        for(MenuItem item : items)
        {
            System.out.println(item.displayMenu());
        }
        System.out.println("Total Harga: Rp. " + String.valueOf(price));
        System.out.println("======================");
    }

}