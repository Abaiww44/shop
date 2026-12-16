public class Cart {
    private Product[] items = new Product[10];
    private int count = 0;

    public boolean isFull() { return count == items.length; }
    public boolean isEmpty() { return count == 0; }

    public void add(Product p) {
        if (isFull()) System.out.println("Корзина переполнена!");
        else {
            items[count++] = p;
            System.out.println("Добавлено.");
        }
    }

    public void showAll() {
        if (isEmpty()) System.out.println("Корзина пуста.");
        for (int i = 0; i < count; i++) items[i].print();
    }

    // перегрузка: поиск по ID или по названию
    public int find(int id) {
        for (int i = 0; i < count; i++)
            if (items[i].getId() == id) return i;
        return -1;
    }

    public int find(String name) {
        for (int i = 0; i < count; i++)
            if (items[i].getName().equalsIgnoreCase(name)) return i;
        return -1;
    }

    public void show(int index) {
        if (index == -1) System.out.println("Товар не найден.");
        else items[index].print();
    }

    public void filterByPrice(double maxPrice) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (items[i].getPrice() <= maxPrice) {
                items[i].print();
                found = true;
            }
        }
        if (!found) System.out.println("Товары не найдены.");
    }

    public void remove(int id) {
        int index = find(id);
        if (index == -1) {
            System.out.println("Товар не найден.");
            return;
        }
        for (int i = index; i < count - 1; i++) items[i] = items[i + 1];
        items[--count] = null;
        System.out.println("Удалено.");
    }

    public double getTotal() {
        double total = 0;
        for (int i = 0; i < count; i++) total += items[i].getFinalPrice();
        return total;
    }

    public void clear() {
        for (int i = 0; i < count; i++) items[i] = null;
        count = 0;
    }
}
