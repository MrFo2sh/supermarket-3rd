import java.util.ArrayList;

public class Item {
    private String name;
    private double price;
    public static ArrayList<Item> menu = new ArrayList<>();


    public static void printMenu(){
        for(Item i : menu)
            System.out.println(i);
    }

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }


    public static Item findItemByName(String name){
        for(Item i : menu)
            if(i.name.equals(name))
                return i;

        return null;
    }

    @Override
    public String toString() {
        return "Item [name=" + name + ", price=" + price + "]";
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    
}
