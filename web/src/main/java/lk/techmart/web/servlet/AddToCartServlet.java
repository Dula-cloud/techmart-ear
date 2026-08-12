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
import lk.techmart.core.model.Product;
import lk.techmart.core.service.CartService;
import lk.techmart.core.service.ProductService;

import javax.naming.InitialContext;
import java.io.IOException;

@WebServlet(urlPatterns = {"/add-to-cart"})
public class AddToCartServlet extends HttpServlet {

    @EJB
    private ProductService productService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject requestData = gson.fromJson(req.getReader(), JsonObject.class);
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        String productIdStr = requestData.has("productId") ? requestData.get("productId").getAsString() : null;
        String qtyStr = requestData.has("qty") ? requestData.get("qty").getAsString() : "1";

        if (productIdStr != null && !productIdStr.isEmpty()) {
            try {
                Long productId = Long.parseLong(productIdStr);
                int qty = Integer.parseInt(qtyStr);

                Product product = productService.getProductById(productId);
                
                if (product != null) {
                    HttpSession session = req.getSession();
                    CartService cartService = (CartService) session.getAttribute("cartService");
                    
                    if (cartService == null) {
                        InitialContext ic = new InitialContext();
                        cartService = (CartService) ic.lookup("java:global/techmart-ear/ejb/CartSessionBean!lk.techmart.core.service.CartService");
                        session.setAttribute("cartService", cartService);
                    }
                    
                    cartService.addItem(product, qty);
                    responseObject.addProperty("status", true);
                    responseObject.addProperty("message", "Product added to cart!");
                } else {
                    responseObject.addProperty("message", "Product not found!");
                }
            } catch (Exception e) {
                responseObject.addProperty("message", "Error: " + e.getMessage());
            }
        } else {
            responseObject.addProperty("message", "Product ID is required");
        }

        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson(responseObject));
    }
}
