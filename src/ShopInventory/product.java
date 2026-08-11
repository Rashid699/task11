public class product implements Sellable{

    private String name;
    private double price;
    private int quantity;

    // Constructor
    public product(String name, double price, int quantity) {
        setName(name);
        setPrice(price);
        setQuantity(quantity);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    public void setPrice(double price) {
        if (price >= 0 && price <= 10000) {
            this.price = price;
        } else {
            System.out.println("Price out of range.");
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity >= 1 && quantity <= 100) {
            this.quantity = quantity;
        } else {
            System.out.println("Quantity must be 1 to 100.");
        }
    }

    @Override
    public void printAllInfo() {
        System.out.println(
                "Category: " + getCategory() +
                        ", Name: " + name +
                        ", Price: " + price +
                        ", Quantity: " + quantity
        );
    }



    @Override
    public double getPrice() {
        return 0;
    }

    @Override
    public String getCategory() {
        return "product";
    }
}
