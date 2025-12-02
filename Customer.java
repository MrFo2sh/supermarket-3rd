import java.util.ArrayList;

public class Customer {
    private String name , addrs;

    private ArrayList<Order> orders;

    private static ArrayList<Customer> customers = new ArrayList<>();

    
    public Customer(String name, String addrs) {
        this.name = name;
        this.addrs = addrs;
        orders = new ArrayList<Order>();

        customers.add(this);
    }


    public static Customer findCustomerByname(String name){
        for(Customer c : customers)
            if(c.name.equalsIgnoreCase(name))
                return c;
        return null;
    }

    public void addOrder(Order order){
        this.orders.add(order);
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;
        if(obj == this) return true;

        if(!(obj instanceof Customer)) return false;

        Customer c2 = (Customer) obj;

        return c2.name.equals(this.name);
    }

    @Override
    public String toString() {
        return "Customer [name=" + name + ", addrs=" + addrs +", Order: "+ orders + "]";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddrs() {
        return addrs;
    }

    public void setAddrs(String addrs) {
        this.addrs = addrs;
    }

    
}
