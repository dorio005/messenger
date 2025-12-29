package ru.fevo.messenger;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import ru.fevo.messenger.repository.postgres.PostgresChatMemberRepository;
import ru.fevo.messenger.repository.postgres.PostgresChatRepository;
import ru.fevo.messenger.repository.postgres.PostgresMessageRepository;
import ru.fevo.messenger.repository.postgres.PostgresUserRepository;
import ru.fevo.messenger.service.ChatService;
import ru.fevo.messenger.service.UserService;
import ru.fevo.messenger.servlet.*;
import ru.fevo.messenger.servlet.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // Создаем репозитории
        var userRepository = new PostgresUserRepository();
        var chatRepository = new PostgresChatRepository();
        var chatMemberRepository = new PostgresChatMemberRepository();
        var messageRepository = new PostgresMessageRepository();

        // Создаем сервисы
        var userService = new UserService(userRepository);
        var chatService = new ChatService(messageRepository, userRepository, chatRepository, chatMemberRepository);

        // Создаем сервлеты
        var loginServlet = new LoginServlet(userService);
        var registrationServlet = new RegistrationServlet(userService);
        var chatsServlet = new ChatsServlet(chatService, userService);
        var logoutServlet = new LogoutServlet(userService);
        var createChatServlet = new CreateChatServlet(chatService, userService);
        var chatServlet = new ChatServlet(chatService, userService);
        var sendMessageServlet = new SendMessageServlet(messageRepository, userService);


        // Настраиваем Jetty
        Server server = new Server(8080); // Порт 8080
        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");
        server.setHandler(context);

        // Добавляем сервлеты в контекст
        context.addServlet(new ServletHolder(loginServlet), "/login");
        context.addServlet(new ServletHolder(registrationServlet), "/register");
        context.addServlet(new ServletHolder(chatsServlet), "/chats");
        context.addServlet(new ServletHolder(logoutServlet), "/logout");
        context.addServlet(new ServletHolder(createChatServlet), "/create-chat");
        context.addServlet(new ServletHolder(chatServlet), "/chat");
        context.addServlet(new ServletHolder(sendMessageServlet),"/sendMessage");

        // Запускаем сервер
        server.start();
        server.join();
    }
}