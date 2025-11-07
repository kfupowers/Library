package ru.kpfu.itis.shakirov.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = "/*", filterName = "Authentication")
public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        String uri = httpServletRequest.getRequestURI();
        HttpSession session = httpServletRequest.getSession(false);
        if(session != null && session.getAttribute("user") != null) {
            request.setAttribute("isAuthenticated", true);
            request.setAttribute("avatarPhotoPath", session.getAttribute("avatarPhotoPath"));
        }
        else request.setAttribute("isAuthenticated", false);
        if (session == null && !uri.contains("login") && !uri.contains("sign_up") && !uri.contains("handle")  && !uri.contains("ajax") && !uri.contains("main_page")) {
           ((HttpServletResponse) response).sendRedirect("/login");
        } else {
            chain.doFilter(request, response);
        }
        }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}