public class Dairy  extends Item{

    private String expDate, brandName;

    public Dairy(String name, double price,String expDate, String brandName ) {
        super(name, price);
        this.expDate = expDate;
        this.brandName = brandName;
    }

    public String getExpDate() {
        return expDate;
    }

    public void setExpDate(String expDate) {
        this.expDate = expDate;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    

}
