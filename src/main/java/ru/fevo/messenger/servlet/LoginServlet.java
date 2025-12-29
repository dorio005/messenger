package ru.fevo.messenger.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.fevo.messenger.service.UserService;

import java.io.IOException;

import static ru.fevo.messenger.servlet.Styles.getCommonStyles;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final UserService userService;

    public LoginServlet(UserService userService) {
        this.userService = userService;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().write("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>Login</title>
                <style>
                    %s
                </style>
            </head>
            <body>
                <div class="container">
                    <h1>Login</h1>
                    <form method="post">
                        <label for="username">Username:</label>
                        <input type="text" id="username" name="username" required><br>
                        <label for="password">Password:</label>
                        <input type="password" id="password" name="password" required><br>
                        <button type="submit">Login</button>
                    </form>
                    <p>Don't have an account? <a href="/register">Register</a></p>
                </div>
            </body>
            </html>
            """.formatted(getCommonStyles()));
    }



    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            userService.authorizeUser(username, password);
            resp.sendRedirect("/chats"); // Перенаправление на страницу чатов
        } catch (RuntimeException e) {
            resp.setContentType("text/html;charset=UTF-8");
            resp.getWriter().write("""
                    <!DOCTYPE html>
                    <html>
                    <head>
                        <title>Login Error</title>
                    </head>
                    <body>
                        <h1>Login Error</h1>
                        <p>Invalid username or password. <a href="/login">Try again</a></p>
                    </body>
                    </html>
                    """);
        }
    }
}