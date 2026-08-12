package lk.techmart.web.servlet;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.techmart.core.model.Product;
import lk.techmart.core.service.ProductService;

import java.io.IOException;

@WebServlet(urlPatterns = {"/add-product"})
public class AddProductServlet extends HttpServlet {

    @EJB
    private ProductService productService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/add-product.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject register = gson.fromJson(req.getReader(), JsonObject.class);
        JsonObject responseObject = new JsonObject();

        responseObject.addProperty("status", Boolean.FALSE);


        String title = register.get("title").getAsString();
        String description = register.get("description").getAsString();
        String price = register.get("price").getAsString();
        String qty = register.get("qty").getAsString();

        if (title == null || title.trim().isEmpty()) {
            responseObject.addProperty("message", "Product title is required");
        } else if (description == null || description.trim().isEmpty()) {
            responseObject.addProperty("message", "Product description is required");
        } else if (price == null || price.trim().isEmpty()) {
            responseObject.addProperty("message", "Product price is required");
        } else if (qty == null || qty.trim().isEmpty()) {
            responseObject.addProperty("message", "Product quantity is required");
        } else {

            try{

                double priceN = Double.parseDouble(price.trim());
                int qtyN = Integer.parseInt(qty.trim());

                Product product = new Product();
                product.setTitle(title);
                product.setDescription(description);
                product.setPrice(priceN);
                product.setQty(qtyN);

                productService.addProduct(product);
                responseObject.addProperty("status", Boolean.TRUE);
                responseObject.addProperty("message", "Product added successfully!");

            } catch (Exception e) {
                System.out.println("Error"+e.getMessage());
            }
        }
        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson(responseObject));
    }
}
