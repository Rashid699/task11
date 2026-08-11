public class Service implements Sellable{

    private String name;
    private double price;
    private int minutes;


    // Constructor
    public Service(String name, double price, int minutes) {
        setName(name);
        setPrice(price);
        setMinutes(minutes);
    }

    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        if (minutes > 0) {
            this.minutes = minutes;
        } else {
            this.minutes = 0;
        }
    }

    @Override
    public void printAllInfo() {
        System.out.println(
                "Category: " + getCategory() +
                        ", Name: " + name +
                        ", Price: " + price +
                        ", Minutes: " + minutes
        );
    }


    public double getPrice() {
        return price;
    }

    @Override
    public String getCategory() {
        return "Service";
    }

    public void setPrice(double price) {
        if (price >= 0 && price <= 10000) {
            this.price = price;
        } else {
            System.out.println("Price out of range.");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

}
