package lk.techmart.core.service;

import jakarta.ejb.Remote;
import lk.techmart.core.dto.CartItem;
import lk.techmart.core.model.Product;

import java.util.List;

@Remote
public interface CartService {
    void addItem(Product product, int quantity);
    List<CartItem> getCartItems();
    double getTotal();
    void clearCart();
}
