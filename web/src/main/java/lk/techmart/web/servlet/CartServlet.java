package lk.techmart.web.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lk.techmart.core.service.CartService;

import java.io.IOException;

@WebServlet(urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        CartService cartService = (CartService) session.getAttribute("cartService");
        
        if (cartService != null) {
            req.setAttribute("cartItems", cartService.getCartItems());
            req.setAttribute("cartTotal", cartService.getTotal());
        }
        
        req.getRequestDispatcher("/views/cart.jsp").forward(req, resp);
    }
}
