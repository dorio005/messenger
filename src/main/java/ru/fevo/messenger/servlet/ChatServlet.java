package ru.fevo.messenger.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.fevo.messenger.model.Chat;
import ru.fevo.messenger.model.Message;
import ru.fevo.messenger.model.User;
import ru.fevo.messenger.service.ChatService;
import ru.fevo.messenger.service.UserService;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import static ru.fevo.messenger.servlet.Styles.getCommonStyles;

@WebServlet("/chat")
public class ChatServlet extends HttpServlet {
    private final ChatService chatService;
    private final UserService userService;

    public ChatServlet(ChatService chatService, UserService userService) {
        this.chatService = chatService;
        this.userService = userService;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!userService.isUserAuthorized()) {
            resp.sendRedirect("/login");
            return;
        }

        String chatIdParam = req.getParameter("id");
        if (chatIdParam == null || chatIdParam.isEmpty()) {
            resp.sendRedirect("/chats");
            return;
        }

        UUID chatId = UUID.fromString(chatIdParam);
        Chat chat = chatService.getChatById(chatId);
        if (chat == null) {
            resp.sendRedirect("/chats");
            return;
        }

        List<Message> messages = chatService.getMessagesFromChat(chat.getName()); // Исправлено: передаем chatId
        List<User> users = chatService.getUsersFromChat(chatId);

        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().write("""
        <!DOCTYPE html>
        <html>
        <head>
            <title>%s</title>
            <style>
                %s
            </style>
        </head>
        <body>
            <div class="chat-container">
                <div class="chat-header">
                    <button class="back-button" onclick="location.href='/chats'">← Back</button>
                    <h2>%s</h2>
                    <div class="user-menu">
                        <button>Users</button>
                        <ul>
        """.formatted(chat.getName(), getCommonStyles(), chat.getName()));

        for (User user : users) {
            resp.getWriter().write("""
            <li>%s</li>
            """.formatted(user.getUsername()));
        }

        resp.getWriter().write("""
                        </ul>
                    </div>
                </div>
                <div class="chat-messages">
    """);

        for (Message message : messages) {
            boolean isSentByCurrentUser = message.getSenderId().equals(userService.getCurrentUser().getId());
            resp.getWriter().write("""
            <div class="message %s">
                <div class="content">%s</div>
            </div>
            """.formatted(isSentByCurrentUser ? "sent" : "", message.getText()));
        }

        // Добавляем форму для отправки сообщения
        resp.getWriter().write("""
                </div>
                <form method="post" action="/sendMessage">
                    <input type="hidden" name="chatId" value="%s">
                    <div class="chat-input">
                        <input type="text" name="messageText" placeholder="Type a message..." required>
                        <button type="submit">Send</button>
                    </div>
                </form>
            </div>
        </body>
        </html>
        """.formatted(chatId));
    }
}