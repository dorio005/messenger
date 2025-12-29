package ru.fevo.messenger.service;

import ru.fevo.messenger.model.Message;
import ru.fevo.messenger.repository.ChatMemberRepository;
import ru.fevo.messenger.repository.ChatRepository;
import ru.fevo.messenger.repository.MessageRepository;
import ru.fevo.messenger.repository.UserRepository;

import java.util.List;
import java.util.UUID;

public class MessageService {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final ChatRepository chatRepository;
    private final ChatMemberRepository chatMemberRepository;

    public MessageService(MessageRepository messageRepository, UserRepository userRepository, ChatRepository chatRepository, ChatMemberRepository chatMemberRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
        this.chatRepository = chatRepository;
        this.chatMemberRepository = chatMemberRepository;
    }

    public List<Message> getMessagesByChatId(UUID chatId) {
        return messageRepository.findMessagesByChatId(chatId);
    }

    public List<Message> getMessagesBySenderId(UUID senderId) {
        return messageRepository.findMessagesBySenderId(senderId);
    }

    public List<Message> getMessagesBySenderIdAndChatId(UUID senderId, UUID chatId) {
        return messageRepository.findMessagesBySenderIdAndChatId(senderId, chatId);
    }
}