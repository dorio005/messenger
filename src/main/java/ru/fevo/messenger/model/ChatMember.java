package ru.fevo.messenger.model;

import java.util.UUID;

public class ChatMember {
    private UUID id;
    private UUID chatId;
    private UUID userId;
    private Boolean isBanned;

    public ChatMember(UUID id, UUID chatId, UUID userId, Boolean isBanned) {
        this.id = id;
        this.chatId = chatId;
        this.userId = userId;
        this.isBanned = isBanned;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getChatId() {
        return chatId;
    }

    public void setChatId(UUID chatId) {
        this.chatId = chatId;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public Boolean getBanned() {
        return isBanned;
    }

    public void setBanned(Boolean banned) {
        isBanned = banned;
    }
}
