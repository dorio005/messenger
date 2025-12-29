package ru.fevo.messenger.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.fevo.messenger.model.Message;
import ru.fevo.messenger.repository.MessageRepository;
import ru.fevo.messenger.service.UserService;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

@WebServlet("/sendMessage")
public class SendMessageServlet extends HttpServlet {
    private final MessageRepository messageRepository;
    private final UserService userService;

    public SendMessageServlet(MessageRepository messageRepository, UserService userService) {
        this.messageRepository = messageRepository;
        this.userService = userService;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!userService.isUserAuthorized()) {
            resp.sendRedirect("/login");
            return;
        }

        String chatIdParam = req.getParameter("chatId");
        String messageText = req.getParameter("messageText");

        if (chatIdParam == null || chatIdParam.isEmpty() || messageText == null || messageText.isEmpty()) {
            resp.sendRedirect("/chats");
            return;
        }

        UUID chatId = UUID.fromString(chatIdParam);

        Message message = new Message(
                UUID.randomUUID(),
                chatId,
                userService.getCurrentUser().getId(),
                messageText,
                LocalDateTime.now()
        );

        messageRepository.addMessage(message);

        // Перенаправляем пользователя обратно в чат
        resp.sendRedirect("/chat?id=" + chatId);
    }
}