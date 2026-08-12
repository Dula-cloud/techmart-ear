package lk.techmart.core.service;

import jakarta.ejb.Remote;

@Remote
public interface AppStatsService {
    void incrementOrderCount();
    long getTotalOrders();
    long getTotalUsers();
    long getTotalProducts();
    void recordAsyncTime(long timeMs);
    long getLastAsyncTime();
}
