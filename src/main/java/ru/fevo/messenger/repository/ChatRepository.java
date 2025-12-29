package ru.fevo.messenger.repository;

import ru.fevo.messenger.model.Chat;

import java.util.UUID;

public interface ChatRepository {
    void addChat(Chat chat);

    void updateChat(Chat chat);

    void deleteChat(Chat chat);

    Chat findChatById(UUID id);

    Chat findChatByName(String chatName);

    Chat findChatBySenderIdAndTargetId(UUID senderId, UUID targetId);
}
