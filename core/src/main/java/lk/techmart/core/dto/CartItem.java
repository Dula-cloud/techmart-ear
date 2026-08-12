package lk.techmart.core.dto;

import lk.techmart.core.model.Product;
import java.io.Serializable;

public class CartItem implements Serializable {
    private Product product;
    private int quantity;
    private double subTotal;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        this.subTotal = product.getPrice() * quantity;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
        this.subTotal = this.product.getPrice() * this.quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.subTotal = this.product.getPrice() * this.quantity;
    }

    public double getSubTotal() {
        return subTotal;
    }
}
