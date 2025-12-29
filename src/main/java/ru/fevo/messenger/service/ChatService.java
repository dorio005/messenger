package ru.fevo.messenger.service;

import ru.alexereh.messenger.model.*;
import ru.fevo.messenger.model.*;
import ru.fevo.messenger.repository.ChatMemberRepository;
import ru.fevo.messenger.repository.ChatRepository;
import ru.fevo.messenger.repository.MessageRepository;
import ru.fevo.messenger.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class ChatService {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final ChatRepository chatRepository;
    private final ChatMemberRepository chatMemberRepository;

    public ChatService(MessageRepository messageRepository, UserRepository userRepository, ChatRepository chatRepository, ChatMemberRepository chatMemberRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
        this.chatRepository = chatRepository;
        this.chatMemberRepository = chatMemberRepository;
    }

    public Chat createChat(String name, UUID creatorId, ChatType type) {
        Chat chat = new Chat(UUID.randomUUID(), name, type);
        chatRepository.addChat(chat);
        chatMemberRepository.addChatMember(new ChatMember(UUID.randomUUID(), chat.getId(), creatorId, false));
        return chat;
    }

    public Chat createGroup(String name, UUID creatorId, List<String> usernames) {
        Chat chat = new Chat(UUID.randomUUID(), name, ChatType.GROUP);
        List<ChatMember> chatMembers = new ArrayList<>();
        for (String username : usernames) {
            User user = userRepository.findUserByUsername(username);
            if (user == null) {
                throw new RuntimeException("User with name " + username + " not found");
            }
            ChatMember chatMember = new ChatMember(UUID.randomUUID(), chat.getId(), user.getId(), false);
            chatMembers.add(chatMember);
        }
        // TODO: transactional
        chatRepository.addChat(chat);
        chatMemberRepository.addChatMember(new ChatMember(UUID.randomUUID(), chat.getId(), creatorId, false));
        for (ChatMember chatMember : chatMembers) {
            chatMemberRepository.addChatMember(chatMember);
        }
        return chat;
    }

    public void addMemberToChat(UUID chatId, UUID userId) {
        Chat chat = chatRepository.findChatById(chatId);
        if (chat != null) {
            UUID chatMemberId = UUID.randomUUID();
            ChatMember chatMember = new ChatMember(chatMemberId, chatId, userId, false);
            chatMemberRepository.addChatMember(chatMember);
        }
    }

    public void sendMessage(String chatName, UUID senderId, String text) {
        Chat chat = chatRepository.findChatByName(chatName);
        User sender = userRepository.findUserById(senderId);
        if (chat != null && sender != null) {
            UUID messageId = UUID.randomUUID();
            Message message = new Message(messageId, chat.getId(), senderId, text, LocalDateTime.now());
            messageRepository.addMessage(message);
        }
    }

    public void sendMessage(UUID chatId, UUID senderId, String text) {
        Chat chat = chatRepository.findChatById(chatId);
        User sender = userRepository.findUserById(senderId);
        if (chat != null && sender != null) {
            UUID messageId = UUID.randomUUID();
            Message message = new Message(messageId, chatId, senderId, text, LocalDateTime.now());
            messageRepository.addMessage(message);
        }
    }

    public void sendDirectMessage(String targetUserName, UUID senderId, String text) {
        User targetUser = userRepository.findUserByUsername(targetUserName);
        Chat chat = chatRepository.findChatBySenderIdAndTargetId(senderId, targetUser.getId());
        if (chat == null) {
            chat = new Chat(UUID.randomUUID(), "", ChatType.PRIVATE);
            chatRepository.addChat(chat);

            addMemberToChat(chat.getId(), targetUser.getId());
            addMemberToChat(chat.getId(), senderId);
        }

        sendMessage(chat.getId(), senderId, text);
    }

    public List<Message> getMessagesFromChat(String chatName) {
        Chat c = chatRepository.findChatByName(chatName);
        return messageRepository.findMessagesByChatId(c.getId());
    }

    public List<Message> getMessagesForUser(UUID userId) {
        var chatMembers = chatMemberRepository.findChatMembersByUserId(userId);
        List<UUID> chatIds = new ArrayList<>();
        for (ChatMember chatMember : chatMembers) {
            chatIds.addAll(chatMemberRepository.findChatIdsByChatMemberId(chatMember.getId()));
        }
        return chatIds.stream()
                .flatMap((uuid -> messageRepository.findMessagesByChatId(uuid).stream()))
                .sorted(Comparator.comparing(Message::getSentAt))
                .toList();
    }

    public List<ChatMember> getMembersFromChat(UUID chatId) {
        return chatMemberRepository.findChatMembersByChatId(chatId);
    }

    public void banMemberFromChat(UUID chatId, UUID userId) {
        List<ChatMember> members = chatMemberRepository.findChatMembersByChatId(chatId);
        for (ChatMember member : members) {
            if (member.getUserId().equals(userId)) {
                member.setBanned(true);
                chatMemberRepository.updateChatMember(member);
                break;
            }
        }
    }

    public List<Chat> getChatsForUser(UUID userId) {
        List<ChatMember> chatMembers = chatMemberRepository.findChatMembersByUserId(userId);
        List<Chat> chats = new ArrayList<>();
        for (ChatMember chatMember : chatMembers) {
            Chat chat = chatRepository.findChatById(chatMember.getChatId());
            if (chat != null) {
                chats.add(chat);
            }
        }
        return chats;
    }

    public List<User> getUsersFromChat(UUID chatId) {
        List<ChatMember> chatMembers = chatMemberRepository.findChatMembersByChatId(chatId);
        List<User> users = new ArrayList<>();
        for (ChatMember chatMember : chatMembers) {
            User user = userRepository.findUserById(chatMember.getUserId());
            if (user != null) {
                users.add(user);
            }
        }
        return users;
    }

    public Chat getChatById(UUID chatId) {
        return chatRepository.findChatById(chatId);
    }
}