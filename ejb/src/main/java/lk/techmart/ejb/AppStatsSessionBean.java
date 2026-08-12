package lk.techmart.ejb;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.techmart.core.service.AppStatsService;

@Singleton
@Startup
public class AppStatsSessionBean implements AppStatsService {

    @PersistenceContext(unitName = "techmartPU")
    private EntityManager em;

    private long totalOrders = 0;
    private long lastAsyncTimeMs = 0;

    @PostConstruct
    public void init() {
        try {
            Long count = em.createQuery("SELECT count(c) FROM CustomerOrder c", Long.class).getSingleResult();
            totalOrders = count != null ? count : 0;
        } catch (Exception e) {
            totalOrders = 0;
        }
    }

    @Override
    public void incrementOrderCount() {
        totalOrders++;
    }

    @Override
    public long getTotalOrders() {
        return totalOrders;
    }

    @Override
    public long getTotalUsers() {
        try {
            return em.createQuery("SELECT count(u) FROM User u", Long.class).getSingleResult();
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public long getTotalProducts() {
        try {
            return em.createQuery("SELECT count(p) FROM Product p", Long.class).getSingleResult();
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public void recordAsyncTime(long timeMs) {
        this.lastAsyncTimeMs = timeMs;
    }

    @Override
    public long getLastAsyncTime() {
        return lastAsyncTimeMs;
    }
}
