package lk.techmart.ejb;

import jakarta.ejb.Stateful;
import lk.techmart.core.dto.CartItem;
import lk.techmart.core.model.Product;
import lk.techmart.core.service.CartService;

import java.util.ArrayList;
import java.util.List;

@Stateful
public class CartSessionBean implements CartService {

    private List<CartItem> cartItems = new ArrayList<>();

    @Override
    public void addItem(Product product, int quantity) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        cartItems.add(new CartItem(product, quantity));
    }

    @Override
    public List<CartItem> getCartItems() {
        return cartItems;
    }

    @Override
    public double getTotal() {
        return cartItems.stream().mapToDouble(CartItem::getSubTotal).sum();
    }

    @Override
    public void clearCart() {
        cartItems.clear();
    }
}
