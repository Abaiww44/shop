public class Food extends Product {
    public Food(int id, String name, double price) { super(id, name, price); }

    @Override
    public double getDiscount() { return 0.05; }
}
