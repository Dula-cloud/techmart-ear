package lk.techmart.core.service;

import jakarta.ejb.Remote;

@Remote
public interface OrderService {
    void placeOrder(Long userId, double totalAmount);
}
