package lk.techmart.web.servlet;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.techmart.core.service.AppStatsService;

import java.io.IOException;

@WebServlet(urlPatterns = {"/stats"})
public class StatsServlet extends HttpServlet {

    @EJB
    private AppStatsService appStatsService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject stats = new JsonObject();
        
        stats.addProperty("totalOrders", appStatsService.getTotalOrders());
        stats.addProperty("totalUsers", appStatsService.getTotalUsers());
        stats.addProperty("totalProducts", appStatsService.getTotalProducts());
        stats.addProperty("lastAsyncTimeMs", appStatsService.getLastAsyncTime());

        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson(stats));
    }
}
