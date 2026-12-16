public abstract class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        setName(name);
        setPrice(price);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void setName(String name) {
        if (name.isEmpty()) this.name = "Без названия";
        else this.name = name;
    }

    public void setPrice(double price) {
        if (price > 0) this.price = price;
        else System.out.println("Цена должна быть больше 0!");
    }

    public abstract double getDiscount(); // скидка у каждого типа своя

    public double getFinalPrice() { return price * (1 - getDiscount()); }

    public void print() {
        System.out.printf("%d. %s: %.2f (со скидкой %.2f)%n", id, name, price, getFinalPrice());
    }
}
