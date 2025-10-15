import java.util.*;
/**
 * Write a description of class Inventory here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Inventory
{
    private Map<String, Integer> stock = new HashMap<String, Integer>();

    
    public Inventory()
    {
        stock.put("Espresso", 15);
        stock.put("Cappuccino", 0);
        stock.put("Latte", 20);
        stock.put("Mocha", 12);
        stock.put("Americano", 15);
        stock.put("Gula", 50);
        stock.put("Susu", 40);
    }

    public int buyItem(String itemName, boolean sugar, boolean milk)
    {
        if(stock.containsKey(itemName) && stock.get(itemName) > 0)
        {
            stock.put(itemName, stock.get(itemName) - 1);
            if(sugar)
            {
                stock.put("Gula", stock.get("Gula") - 1);
            }
            if(milk)
            {
                stock.put("Susu", stock.get("Susu") - 1);
            }
            return 1;
        }
        else
        {
            return 0;
        }
    }

    public void cekStock()
    {
        System.out.println("=== Stock Menu ===");
        for(Map.Entry<String, Integer> entry : stock.entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

}