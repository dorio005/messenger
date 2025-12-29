package ru.fevo.messenger.controller;

import ru.fevo.messenger.model.ChatType;
import ru.fevo.messenger.model.Message;
import ru.fevo.messenger.service.ChatService;
import ru.fevo.messenger.service.MessageService;
import ru.fevo.messenger.service.UserService;

import java.util.List;
import java.util.Scanner;

public class ConsoleController {
    private final ChatService chatService;
    private final MessageService messageService;
    private final UserService userService;

    private final Scanner scanner = new Scanner(System.in);

    public ConsoleController(ChatService chatService, MessageService messageService, UserService userService) {
        this.chatService = chatService;
        this.messageService = messageService;
        this.userService = userService;
    }

    public void run() {
        while (true) {
            printHelp();
            processCommands();
        }
    }

    private void printHelp() {
        if (userService.isUserAuthorized()) {
            System.out.println("Hello, " + userService.getCurrentUser().getUsername() + "! You are authorized!");
        }
        else {
            System.out.println("Hello, you are not authorized!");
        }

        System.out.println("You can do the following actions:");

        System.out.println("User menu:");

        System.out.println("exit - Stop running program");

        if (userService.isUserAuthorized()) {
            System.out.println("ban - Ban user in chat or for DM");
            System.out.println("all_msg - List all messages for current user");
            System.out.println("send_msg - Send message to group chat or room");
            System.out.println("new_room - Create new room");
            System.out.println("new_group - Create new group");
            System.out.println("dm - Direct message person");
            System.out.println("logout - Log out from account");
        }
        else {
            System.out.println("login - Log in into account");
            System.out.println("register - Register a new account");
        }

    }

    private void processLogin() {
        String username = readString("Enter username: ");
        String password = readString("Enter password: ");

        try {
            userService.authorizeUser(username, password);
        }
        catch (RuntimeException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private void processRegister() {
        String username = readString("Enter username: ");
        String email = readString("Enter email: ");
        String password = readString("Enter password: ");

        try {
            userService.registerUser(username, email, password);
        }
        catch (RuntimeException exception) {
            System.out.println(exception.getMessage());
        }

    }

    private void processLogout() {
        userService.logoutCurrentUser();
    }

    private void processSendMessage() {
        String chatName = readString("Enter an chat name: ");
        String messageText = readString("Enter an message: ");

        try {
            chatService.sendMessage(chatName, userService.getCurrentUser().getId(), messageText);
            System.out.println("The message is sent!");
        }
        catch (RuntimeException exception) {
            System.out.println("Try again!");
        }
    }

    private void processSendDM() {
        String targetUsername = readString("Enter an user name: ");
        String messageText = readString("Enter an message: ");

        try {
            chatService.sendDirectMessage(targetUsername, userService.getCurrentUser().getId(), messageText);
            System.out.println("The message is sent!");
        }
        catch (RuntimeException exception) {
            System.out.println("Try again!");
        }
    }

    private void processCreateRoom() {
        String roomName = readString("Enter an chat name: ");

        try {
            chatService.createChat(roomName, userService.getCurrentUser().getId(), ChatType.ROOM);
            System.out.println("The room is created!");
        }
        catch (RuntimeException exception) {
            System.out.println("Try again!");
        }

    }

    private void processCreateGroup() {
        String groupName = readString("Enter an chat name: ");
        List<String> usernames = readList("Enter usernames separated by space: ");

        try {
            chatService.createGroup(groupName, userService.getCurrentUser().getId(), usernames);
            System.out.println("The group is created!");
        }
        catch (RuntimeException exception) {
            System.out.println("Try again!");
        }
    }

    private void processShowAllMessages() {
        List<Message> messages = chatService.getMessagesForUser(userService.getCurrentUser().getId());

        for (Message message : messages) {
            System.out.printf("CHAT %s, USER %s: %s\n", message.getChatId(), message.getSenderId(), message.getText());
        }
    }

    private void processCommands() {
        String commandLine = readString("Enter an command:");

        if (commandLine.equals("login")) {
            processLogin();
        }
        else if (commandLine.equals("register")) {
            processRegister();
        }
        else if (commandLine.equals("logout")) {
            processLogout();
        }
        else if (commandLine.equals("exit")) {
            System.exit(0);
        }
        else if (commandLine.equals("dm")) {
            processSendDM();
        }
        else if (commandLine.equals("send_msg")) {
            processSendMessage();
        }
        else if (commandLine.equals("all_msg")) {
            processShowAllMessages();
        }
        else if (commandLine.equals("new_room")) {
            processCreateRoom();
        }
        else if (commandLine.equals("new_group")) {
            processCreateGroup();
        }
        else {
            System.out.println("Please, write valid command again!");
        }
    }

    private String readString(String invitation) {
        System.out.println(invitation);
        return scanner.nextLine();
    }

    private Integer readInt(String invitation) {
        System.out.println(invitation);
        return scanner.nextInt();
    }

    private List<String> readList(String invitation) {
        System.out.println(invitation);
        String line = scanner.nextLine();
        return List.of(line.split("\\s+"));
    }
}
