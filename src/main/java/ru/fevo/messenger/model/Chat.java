package ru.fevo.messenger.model;

import java.util.UUID;

public class Chat {
    private UUID id;
    private String name;
    private ChatType type;

    public Chat(UUID id, String name, ChatType type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ChatType getType() {
        return type;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(ChatType type) {
        this.type = type;
    }
}
