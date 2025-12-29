package ru.fevo.messenger.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.fevo.messenger.service.UserService;

import java.io.IOException;

import static ru.fevo.messenger.servlet.Styles.getCommonStyles;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
    private final UserService userService;

    public RegistrationServlet(UserService userService) {
        this.userService = userService;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().write("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>Registration</title>
                <style>
                    %s
                </style>
            </head>
            <body>
                <div class="container">
                    <h1>Registration</h1>
                    <form method="post">
                        <label for="username">Username:</label>
                        <input type="text" id="username" name="username" required><br>
                        <label for="email">Email:</label>
                        <input type="email" id="email" name="email" required><br>
                        <label for="password">Password:</label>
                        <input type="password" id="password" name="password" required><br>
                        <button type="submit">Register</button>
                    </form>
                    <p>Already have an account? <a href="/login">Login</a></p>
                </div>
            </body>
            </html>
            """.formatted(getCommonStyles()));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            userService.registerUser(username, email, password);
            resp.sendRedirect("/login"); // Перенаправление на страницу входа
        } catch (RuntimeException e) {
            resp.setContentType("text/html;charset=UTF-8");
            System.out.println(e.getMessage());
            resp.getWriter().write("""
                    <!DOCTYPE html>
                    <html>
                    <head>
                        <title>Registration Error</title>
                    </head>
                    <body>
                        <h1>Registration Error</h1>
                        <p>""".formatted(e.getMessage()) + """
                        <a href="/register">Try again</a></p>
                    </body>
                    </html>
                    """);
        }
    }
}