package week03.invoice;

public class Invoice {

    private String Number;
    private String Description;
    private int quantity;
    private double partprice;

    public Invoice(String Number, String Description, int quantity, double partprice) {
        this.Number = Number;
        this.Description = Description;
        this.quantity = quantity;
        this.partprice = partprice;
    }

    public String getNumber() {
        return Number;
    }

    public void setNumber(String Number) {
        this.Number = Number;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getpartprice() {
        return partprice;
    }

    public void setpartprice(double partprice) {
        this.partprice = partprice;
    }
}
