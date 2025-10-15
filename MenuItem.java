import java.util.*;
/**
 * Write a description of class MenuItem here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MenuItem
{
    private String menuname;
    private int price;
    
    public MenuItem(String name, int price)
    {
        this.menuname = name;
        this.price = price;
    }

    public String getMenuName()
    {
        return menuname;
    }

    public int getPrice()
    {
        return price;
    }

    public String displayMenu()
    {
        return menuname + " : Rp. " + String.valueOf(price);
    }

}