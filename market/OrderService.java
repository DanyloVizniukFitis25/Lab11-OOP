import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class OrderService {
    private final List<Order> orders;

    public OrderService(List<Order> initial) {
        this.orders = new ArrayList<>(initial);
    }

    public Order add(String customer, String category, double amount) {
        Order order = new Order(orders.size() + 1, customer, category, amount, Status.NEW);
        orders.add(order);
        return order;
    }

    public void updateStatus(int id, Status status) {
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            if (order.id() == id) {
                orders.set(i, new Order(id, order.customer(), order.category(), order.amount(), status));
                return;
            }
        }
        throw new IllegalArgumentException("Замовлення не знайдено: " + id);
    }

    public List<Order> getOrders() {
        return List.copyOf(orders);
    }

    public List<Order> findByStatus(Status status) {
        List<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (order.status() == status) {
                result.add(order);
            }
        }
        return result;
    }

    public int countMoreExpensive(double limit) {
        int count = 0;
        for (Order order : orders) {
            if (order.amount() > limit) {
                count++;
            }
        }
        return count;
    }

    public List<Order> sortedByAmount() {
        List<Order> result = new ArrayList<>(orders);
        Collections.sort(result, new Comparator<Order>() {
            @Override
            public int compare(Order first, Order second) {
                return Double.compare(second.amount(), first.amount());
            }
        });
        return result;
    }

    public double totalRevenue() {
        double total = 0;
        for (Order order : orders) {
            if (order.status() != Status.CANCELLED) {
                total += order.amount();
            }
        }
        return total;
    }

    public Map<String, Double> revenueByCategory() {
        Map<String, Double> result = new TreeMap<>();
        for (Order order : orders) {
            if (order.status() != Status.CANCELLED) {
                result.put(order.category(), result.getOrDefault(order.category(), 0.0) + order.amount());
            }
        }
        return result;
    }

    public List<String> customers() {
        List<String> result = new ArrayList<>();
        for (Order order : orders) {
            if (!result.contains(order.customer())) {
                result.add(order.customer());
            }
        }
        return result;
    }

    public Order mostExpensive() {
        Order best = null;
        for (Order order : orders) {
            if (best == null || order.amount() > best.amount()) {
                best = order;
            }
        }
        return best;
    }

    public void printAll() {
        for (Order order : orders) {
            System.out.printf("#%d %-10s %-10s %9.2f %s%n",
                    order.id(), order.customer(), order.category(), order.amount(), order.status());
        }
    }
}
