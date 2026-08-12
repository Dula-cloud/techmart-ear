package lk.techmart.web.servlet;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lk.techmart.core.model.User;
import lk.techmart.core.service.UserService;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @EJB
    private UserService userService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject register = gson.fromJson(req.getReader(), JsonObject.class);
        JsonObject responseObject = new JsonObject();

        responseObject.addProperty("status", Boolean.FALSE);


        String firstName = register.get("firstName").getAsString();
        String lastName = register.get("lastName").getAsString();
        String email = register.get("email").getAsString();
        String password = register.get("password").getAsString();
        String confirmPassword = register.get("confirmPassword").getAsString();
        String address = register.get("address").getAsString();

        if (firstName == null || firstName.trim().isEmpty()) {
            responseObject.addProperty("message", "First name is required.");
        } else if (lastName == null || lastName.trim().isEmpty()) {
            responseObject.addProperty("message", "Last name is required.");
        } else if (email == null || email.trim().isEmpty()) {
            responseObject.addProperty("message", "Email is required.");
        } else if (password == null || password.trim().isEmpty()) {
            responseObject.addProperty("message", "Password is required.");
        } else if (confirmPassword == null || confirmPassword.trim().isEmpty()) {
            responseObject.addProperty("message", "Confirm password is required.");
        } else if (address == null || address.trim().isEmpty()) {
            responseObject.addProperty("message", "Address is required.");
        } else if (!password.equals(confirmPassword)) {
            responseObject.addProperty("message", "Password does not match.");
        } else {
            User newUser = new User();
            newUser.setFirstName(firstName);
            newUser.setLastName(lastName);
            newUser.setEmail(email);
            newUser.setPassword(password);
            newUser.setAddress(address);
            userService.addUser(newUser);
            responseObject.addProperty("status", Boolean.TRUE);
            responseObject.addProperty("message", "User has been successfully registered");
        }

        resp.setContentType("application/json");
        resp.getWriter().print(gson.toJson(responseObject));


    }
}
