package ru.fevo.messenger.repository;

import ru.fevo.messenger.model.Message;

import java.util.List;
import java.util.UUID;

public interface MessageRepository {
    void addMessage(Message msg);

    void updateMessage(Message msg);

    void deleteMessage(Message msg);

    Message findMessageById(UUID id);

    List<Message> findMessagesByChatId(UUID chatId);
    List<Message> findMessagesBySenderId(UUID senderId);

    List<Message> findMessagesBySenderIdAndChatId(UUID senderId, UUID chatId);
}
