import java.util.Arrays;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product(202648315, "Гайковерт аккумуляторный", 7808, "Гайковерты");
        Product product2 = new Product(218198265, "Шашлычный набор", 3162, "Наборы для пикника");
        Product product3 = new Product(262605953, "Маска для волос", 1100, "Косметика");
        Product product4 = new Product(220403713, "Подушки ", 837, "Подушки ");
        System.out.println(product1);
        System.out.println(product2);
        System.out.println(product3);
        System.out.println(product4);
        boolean equality1 = Objects.equals(product1, product2);
        boolean equality2 = Objects.equals(product1, product3);
        boolean equality3 = Objects.equals(product1, product4);
        System.out.println(equality1);
        System.out.println(equality2);
        System.out.println(equality3);
        Product[] basket1 = {product1, product2};
        Product[] basket2 = {product1};
        Product[] basket3 = {product4, product3, product2};
        Order order1 = new Order("Алексей Кукояка - ", basket1);
        Order order2 = new Order("Игорь Синица - ", basket2);
        Order order3 = new Order("Валерий Меладзе - ", basket3);
        boolean equalityOrder1 = Objects.equals(order1, order2);
        boolean equalityOrder2 = Objects.equals(order1, order3);
        boolean equalityOrder3 = Objects.equals(order2, order3);
        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(equalityOrder1);
        System.out.println(equalityOrder2);
        System.out.println(equalityOrder3);
    }
}
