package ru.fevo.messenger.repository.memory;

import ru.fevo.messenger.model.Message;
import ru.fevo.messenger.repository.MessageRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class MemoryMessageRepository implements MessageRepository {
    private final List<Message> messageList = new ArrayList<>();

    @Override
    public void addMessage(Message msg) {
        messageList.add(msg);
    }

    @Override
    public void updateMessage(Message msg) {
        for (int i = 0; i < messageList.size(); i++) {
            if (messageList.get(i).getId().equals(msg.getId())) {
                messageList.set(i, msg);
                break;
            }
        }
    }

    @Override
    public void deleteMessage(Message msg) {
        messageList.removeIf(m -> m.getId().equals(msg.getId()));
    }

    @Override
    public Message findMessageById(UUID id) {
        for (Message msg : messageList) {
            if (msg.getId().equals(id)) {
                return msg;
            }
        }
        return null;
    }

    @Override
    public List<Message> findMessagesByChatId(UUID chatId) {
        return messageList.stream()
                .filter(msg -> msg.getChatId().equals(chatId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Message> findMessagesBySenderId(UUID senderId) {
        return messageList.stream()
                .filter(msg -> msg.getSenderId().equals(senderId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Message> findMessagesBySenderIdAndChatId(UUID senderId, UUID chatId) {
        return messageList.stream()
                .filter(msg -> msg.getSenderId().equals(senderId) && msg.getChatId().equals(chatId))
                .collect(Collectors.toList());
    }
}
