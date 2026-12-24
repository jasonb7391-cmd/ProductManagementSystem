public class Product {
    private static int idGenerator = 1;

    private int id;
    private String name;
    private String category;
    private double price;

    public Product() {
        id = idGenerator;
        idGenerator++;
    }

    public Product(String name, String category, double price) {
        id = idGenerator;
        idGenerator++;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Category: " + category + ", Price: " + price;
    }
}
