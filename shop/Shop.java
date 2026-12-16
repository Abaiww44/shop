import java.util.Scanner;

public class Shop {
    private static Scanner in = new Scanner(System.in);
    private static Cart cart = new Cart();
    private static double balance = 500;
    private static int nextId = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.printf("%nБаланс: %.2f%n", balance);
            System.out.println("1-Добавить  2-Корзина  3-Поиск по ID  4-Поиск по названию");
            System.out.println("5-Фильтр по цене  6-Удалить  7-Оплатить  0-Выход");

            switch (readInt("Выбор: ")) {
                case 1 -> addProduct();
                case 2 -> {
                    cart.showAll();
                    System.out.printf("Итого: %.2f%n", cart.getTotal());
                }
                case 3 -> cart.show(cart.find(readInt("ID: ")));
                case 4 -> cart.show(cart.find(readText("Название: ")));
                case 5 -> cart.filterByPrice(readNumber("Максимальная цена: "));
                case 6 -> cart.remove(readInt("ID: "));
                case 7 -> pay();
                case 0 -> { return; }
                default -> System.out.println("Нет такого пункта.");
            }
        }
    }

    private static void addProduct() {
        if (cart.isFull()) {
            System.out.println("Корзина переполнена!");
            return;
        }
        int type = readInt("Тип (1-Еда, 2-Электроника): ");
        if (type != 1 && type != 2) {
            System.out.println("Нет такого типа.");
            return;
        }
        String name = readText("Название: ");
        double price = readNumber("Цена: ");
        if (price == 0) {
            System.out.println("Цена должна быть больше 0!");
            return;
        }
        if (type == 1) cart.add(new Food(nextId++, name, price));
        else cart.add(new Electronics(nextId++, name, price));
    }

    private static void pay() {
        double total = cart.getTotal();
        if (cart.isEmpty()) System.out.println("Корзина пуста.");
        else if (total > balance) System.out.println("Недостаточно средств!");
        else {
            balance -= total;
            cart.clear();
            System.out.printf("Оплачено: %.2f%n", total);
        }
    }

    private static String readText(String message) {
        System.out.print(message);
        return in.nextLine().trim();
    }

    private static double readNumber(String message) {
        while (true) {
            try {
                double x = Double.parseDouble(readText(message).replace(',', '.'));
                if (x >= 0 && Double.isFinite(x)) return x;
            } catch (NumberFormatException e) {
                // не число: спросим ещё раз
            }
            System.out.println("Введите неотрицательное число!");
        }
    }

    private static int readInt(String message) {
        while (true) {
            double x = readNumber(message);
            if (x == (int) x) return (int) x;
            System.out.println("Введите целое число!");
        }
    }
}
