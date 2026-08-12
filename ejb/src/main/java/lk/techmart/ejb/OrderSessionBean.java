package lk.techmart.ejb;

import jakarta.annotation.Resource;
import jakarta.ejb.Asynchronous;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.techmart.core.model.CustomerOrder;
import lk.techmart.core.service.AppStatsService;
import lk.techmart.core.service.OrderService;

import java.util.Date;

@Stateless
public class OrderSessionBean implements OrderService {

    @PersistenceContext(unitName = "techmartPU")
    private EntityManager em;

    @EJB
    private AppStatsService appStatsService;

    @Resource(mappedName = "jms/TechMartConnectionFactory")
    private ConnectionFactory connectionFactory;

    @Resource(mappedName = "jms/OrderQueue")
    private Queue orderQueue;

    @Override
    public void placeOrder(Long userId, double totalAmount) {
        // Persist order
        CustomerOrder order = new CustomerOrder(userId, totalAmount, new Date(), "PENDING");
        em.persist(order);
        em.flush(); // To get the ID

        // Update stats
        appStatsService.incrementOrderCount();

        // Send JMS Message
        try (JMSContext context = connectionFactory.createContext()) {
            context.createProducer().send(orderQueue, String.valueOf(order.getId()));
            System.out.println("Sent Order ID " + order.getId() + " to JMS Queue");
        } catch (Exception e) {
            System.err.println("Failed to send JMS message: " + e.getMessage());
        }

        // Call asynchronous method to simulate sending an email/notification
        sendConfirmationNotification(order.getId());
    }

    @Asynchronous
    public void sendConfirmationNotification(Long orderId) {
        long startTime = System.currentTimeMillis();
        System.out.println("Starting Async Email Notification for Order ID: " + orderId);
        try {
            // Simulate processing
            Thread.sleep(1500); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        long endTime = System.currentTimeMillis();
        long processingTime = endTime - startTime;
        System.out.println("Async Email Notification completed in " + processingTime + " ms.");
        
        // Log execution time to singleton
        appStatsService.recordAsyncTime(processingTime);
    }
}
