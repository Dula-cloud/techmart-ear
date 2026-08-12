package lk.techmart.ejb;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.jms.TextMessage;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.techmart.core.model.CustomerOrder;

@MessageDriven(
        activationConfig = {
                @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Queue"),
                @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "jms/OrderQueue")
        }
)
public class OrderProcessingMDB implements MessageListener {

    @PersistenceContext(unitName = "techmartPU")
    private EntityManager em;

    @Override
    public void onMessage(Message message) {
        if (message instanceof TextMessage) {
            try {
                String orderIdStr = ((TextMessage) message).getText();
                System.out.println("MDB Received Order Processing Request for Order ID: " + orderIdStr);
                
                Long orderId = Long.parseLong(orderIdStr);

                Thread.sleep(2000); 

                // Update order status
                CustomerOrder order = em.find(CustomerOrder.class, orderId);
                if (order != null) {
                    order.setStatus("PROCESSED");
                    em.merge(order);
                    System.out.println("Order " + orderId + " marked as PROCESSED.");
                }

            } catch (JMSException | InterruptedException e) {
                System.err.println("Error processing JMS message: " + e.getMessage());
            }
        } else {
            System.err.println("MDB received an unknown message type.");
        }
    }
}
