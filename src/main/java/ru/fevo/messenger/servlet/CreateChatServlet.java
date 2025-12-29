package ru.fevo.messenger.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.fevo.messenger.model.ChatType;
import ru.fevo.messenger.service.ChatService;
import ru.fevo.messenger.service.UserService;

import java.io.IOException;
import java.util.UUID;

import static ru.fevo.messenger.servlet.Styles.getCommonStyles;

@WebServlet("/create-chat")
public class CreateChatServlet extends HttpServlet {
    private final ChatService chatService;
    private final UserService userService;

    public CreateChatServlet(ChatService chatService, UserService userService) {
        this.chatService = chatService;
        this.userService = userService;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!userService.isUserAuthorized()) {
            resp.sendRedirect("/login");
            return;
        }

        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().write("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>Create Chat</title>
                <style>
                    %s
                </style>
            </head>
            <body>
                <div class="container">
                    <h1>Create New Chat</h1>
                    <form method="post">
                        <label for="chatName">Chat Name:</label>
                        <input type="text" id="chatName" name="chatName" required><br>
                        <button type="submit">Create</button>
                    </form>
                    <a href="/chats">Back to Chats</a>
                </div>
            </body>
            </html>
            """.formatted(getCommonStyles()));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!userService.isUserAuthorized()) {
            resp.sendRedirect("/login");
            return;
        }

        String chatName = req.getParameter("chatName");
        UUID creatorId = userService.getCurrentUser().getId();

        // Создаем новый чат
        chatService.createChat(chatName, creatorId, ChatType.GROUP);

        // Перенаправляем на страницу чатов
        resp.sendRedirect("/chats");
    }
}