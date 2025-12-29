package ru.fevo.messenger.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.fevo.messenger.model.Chat;
import ru.fevo.messenger.service.ChatService;
import ru.fevo.messenger.service.UserService;

import java.io.IOException;
import java.util.List;

import static ru.fevo.messenger.servlet.Styles.getCommonStyles;

@WebServlet("/chats")
public class ChatsServlet extends HttpServlet {
    private final ChatService chatService;
    private final UserService userService;

    public ChatsServlet(ChatService chatService, UserService userService) {
        this.chatService = chatService;
        this.userService = userService;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!userService.isUserAuthorized()) {
            resp.sendRedirect("/login");
            return;
        }

        var currentUser = userService.getCurrentUser();
        List<Chat> chats = chatService.getChatsForUser(currentUser.getId());

        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().write("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>Chats</title>
                <style>
                    %s
                </style>
            </head>
            <body>
                <div class="container">
                    <h1>Chats</h1>
                    <ul class="chat-list">
            """.formatted(getCommonStyles()));

        for (Chat chat : chats) {

            resp.getWriter().write("""
                <li class="chat-item" onclick="location.href='/chat?id=%s'">
                    <div class="avatar">%s</div>
                    <div class="chat-info">
                        <h3>%s</h3>
                    </div>
                </li>
                """.formatted(chat.getId(), chat.getName().charAt(0), chat.getName()));
        }

        resp.getWriter().write("""
                    </ul>
                    <div class="actions">
                        <button class="start-chat" onclick="location.href='/create-chat'">Start New Chat</button>
                        <button class="logout" onclick="location.href='/logout'">Logout</button>
                    </div>
                </div>
            </body>
            </html>
            """);
    }
}