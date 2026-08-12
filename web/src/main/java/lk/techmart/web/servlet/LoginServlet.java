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
import lk.techmart.core.service.UserService;

import java.io.IOException;

@WebServlet(urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    @EJB
    UserService userService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject login = gson.fromJson(req.getReader(), JsonObject.class);
        JsonObject responseObject = new JsonObject();

        String email = login.get("email").getAsString();
        String password = login.get("password").getAsString();

        responseObject.addProperty("status", Boolean.FALSE);

        if (email.isEmpty()) {
            responseObject.addProperty("message", "email cannot be empty");
        } else if (password.isEmpty()) {
            responseObject.addProperty("message", "password cannot be empty");
        } else {
            
            User user =  userService.getUserByEmail(email);

            if(user == null){
                responseObject.addProperty("message", "User not found with this email");
            }else{
                if(!user.getPassword().equals(password)){
                    responseObject.addProperty("message", "Password incorrect");
                }else{
                    responseObject.addProperty("status", Boolean.TRUE);

                    HttpSession session = req.getSession();
                    session.setAttribute("user",user);
                    responseObject.addProperty("redirectUrl",req.getContextPath()+"/index.jsp");
                    responseObject.addProperty("message", "login success");

                }
            }

        }

        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson(responseObject));

    }
}
