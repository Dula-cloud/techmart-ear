package lk.techmart.web.servlet;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lk.techmart.core.model.User;
import lk.techmart.core.service.CartService;
import lk.techmart.core.service.OrderService;

import java.io.IOException;

@WebServlet(urlPatterns = {"/checkout"})
public class CheckoutServlet extends HttpServlet {

    @EJB
    private OrderService orderService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;
        CartService cartService = (session != null) ? (CartService) session.getAttribute("cartService") : null;

        if (user == null) {
            responseObject.addProperty("message", "You must be logged in to checkout.");
        } else if (cartService == null || cartService.getCartItems().isEmpty()) {
            responseObject.addProperty("message", "Your cart is empty.");
        } else {
            try {
                double total = cartService.getTotal();
                orderService.placeOrder(user.getId(), total);
                
                // Clear the cart after successful order
                cartService.clearCart();
                
                responseObject.addProperty("status", true);
                responseObject.addProperty("message", "Order placed successfully!");
                responseObject.addProperty("redirectUrl", req.getContextPath() + "/index.jsp");

            } catch (Exception e) {
                responseObject.addProperty("message", "Checkout failed: " + e.getMessage());
            }
        }

        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson(responseObject));
    }
}
