package lk.techmart.core.service;

import jakarta.ejb.Remote;
import lk.techmart.core.model.Product;

import java.util.List;

@Remote
public interface ProductService {

    void addProduct(Product product);
    List<Product> getProducts();
    Product getProductById(Long id);
}
