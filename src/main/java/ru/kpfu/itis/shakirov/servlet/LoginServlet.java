package ru.kpfu.itis.shakirov.servlet;

import ru.kpfu.itis.shakirov.service.impl.UserServiceImpl;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "Login", urlPatterns = "/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.sendRedirect("login.ftl");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String login = req.getParameter("login");
        String password = req.getParameter("password");

        if (new UserServiceImpl().getByLoginAndPassword(login, password)) {
            // logic to authenticate user

            // session
            HttpSession httpSession = req.getSession();
            httpSession.setAttribute("user", login);
            int role =new UserServiceImpl().getByLogin(login).getRole();
            httpSession.setAttribute("role", role);
            httpSession.setMaxInactiveInterval(60 * 60);
            httpSession.setAttribute("avatarPhotoPath", new UserServiceImpl().getByLogin(login).getPhotoPath());
            // cookie
            Cookie cookie = new Cookie("user", login);
            cookie.setMaxAge(24 * 60 * 60);

            resp.addCookie(cookie);

            resp.sendRedirect("/main_page");
        } else {
            resp.sendRedirect("/login");
        }
    }

}
