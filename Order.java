import java.util.ArrayList;
import java.util.Date;

public class Order {
    private int id;
    private static int counter = 0;
    private Customer customer;
    private String createdAt;

    private ArrayList<Item> products;

    public Order(Customer customer){
        id = ++counter;
        createdAt = new Date().toString();
        products = new ArrayList<Item>();
        this.customer = customer;
        customer.addOrder(this);
    }


    public void addItem(Item item){
        products.add(item);
    }


    public double getTotalPrice(){
        double sum = 0;

        for(Item p : products)
            sum+=p.getPrice();

        return sum;
    }


    @Override
    public String toString() {
        return "Order [id=" + id + ", customer=" + customer + ", createdAt=" + createdAt + ", products=" + products
                + ", getTotalPrice()=" + getTotalPrice() + "]";
    }

    

}
