package ru.fevo.messenger.repository.memory;

import ru.fevo.messenger.model.Chat;
import ru.fevo.messenger.model.ChatMember;
import ru.fevo.messenger.model.ChatType;
import ru.fevo.messenger.repository.ChatMemberRepository;
import ru.fevo.messenger.repository.ChatRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MemoryChatRepository implements ChatRepository {
    private final List<Chat> chats = new ArrayList<>();
    private final ChatMemberRepository chatMemberRepository;

    public MemoryChatRepository(ChatMemberRepository chatMemberRepository) {
        this.chatMemberRepository = chatMemberRepository;
    }

    @Override
    public void addChat(Chat chat) {
        chat.setId(UUID.randomUUID());
        chats.add(chat);
    }

    @Override
    public void updateChat(Chat chat) {
        for (int i = 0; i < chats.size(); i++) {
            if (chats.get(i).getId().equals(chat.getId())) {
                chats.set(i, chat);
                break;
            }
        }
    }

    @Override
    public void deleteChat(Chat chat) {
        chats.removeIf(c -> c.getId().equals(chat.getId()));
    }

    @Override
    public Chat findChatById(UUID id) {
        return chats.stream().filter((c) -> c.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Chat findChatByName(String chatName) {
        return chats.stream().filter((c) -> c.getName().equals(chatName)).findFirst().orElse(null);
    }

    @Override
    public Chat findChatBySenderIdAndTargetId(UUID senderId, UUID targetId) {
        for (Chat chat : chats) {
            if (chat.getType() == ChatType.PRIVATE) {
                List<ChatMember> members = chatMemberRepository.findChatMembersByChatId(chat.getId());
                if (members.stream().anyMatch(member -> member.getUserId().equals(senderId)) &&
                        members.stream().anyMatch(member -> member.getUserId().equals(targetId))) {
                    return chat;
                }
            }
        }
        return null;
    }
}
