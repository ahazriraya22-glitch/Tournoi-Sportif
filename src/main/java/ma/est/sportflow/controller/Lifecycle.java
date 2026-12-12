package ma.est.sportflow.controller;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import ma.est.sportflow.dao.DB;
@WebListener public class Lifecycle implements ServletContextListener {
 public void contextDestroyed(ServletContextEvent event){DB.close();}
}
