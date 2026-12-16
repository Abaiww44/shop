public class Electronics extends Product {
    public Electronics(int id, String name, double price) { super(id, name, price); }

    @Override
    public double getDiscount() { return 0.10; }
}
