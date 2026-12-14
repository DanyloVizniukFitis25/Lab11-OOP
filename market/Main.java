import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        OrderService service = new OrderService(new ArrayList<>());
        ShopFacade shop = new ShopFacade(DemoData.catalog(), service);

        System.out.println("=== Каталог ===");
        System.out.print(shop.showCatalog());

        DemoData.fill(shop);

        System.out.println("\n=== Замовлення ===");
        service.printAll();

        System.out.printf("%nЗагальний дохід: %.2f%n", shop.totalRevenue());
        System.out.println("Дохід за категоріями: " + shop.revenueByCategory());

        System.out.println("\n=== Помилкові дії ===");
        try {
            shop.placeOrder("Мельник", "Ноутбуки");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Product("Чохол", 300).add(new Product("Плівка", 100));
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }
    }
}
