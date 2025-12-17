import java.util.Arrays;
import java.util.Objects;

public class Order {
    private String customer;
    private Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return "Покупатель - " + this.customer + Arrays.toString(basket);
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Order order = (Order) o;
        if (!Objects.equals(this.customer, order.customer)) {
            return false;
        }
        if (this.basket == null || order.basket == null) {
            return this.basket == order.basket;
        }
        if (this.basket.length != order.basket.length) {
            return false;
        }
        for (int i = 0; i < this.basket.length; i++) {
            Product thisProduct = this.basket[i];
            Product otherProduct = order.basket[i];
            if (!Objects.equals(thisProduct.getCategory(), otherProduct.getCategory())) {
                return false;
            }
        }
        return true;
    }

}
