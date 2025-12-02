public class FruitAndVegies extends Item {

    private double weight;

    public FruitAndVegies(String name, double price, double weight) {
        super(name, price);
        this.weight = weight;
    }
    
    public double getPrice() {
        return super.getPrice() * weight;
    }

    @Override
    public String toString() {
        return super.toString() + ", weight: " + weight +", packPrice: " + this.getPrice();
    }



}
