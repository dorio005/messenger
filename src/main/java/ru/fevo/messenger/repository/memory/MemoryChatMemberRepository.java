package ru.fevo.messenger.repository.memory;

import ru.fevo.messenger.model.ChatMember;
import ru.fevo.messenger.repository.ChatMemberRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MemoryChatMemberRepository implements ChatMemberRepository {
    private final List<ChatMember> chatMembers = new ArrayList<>();

    @Override
    public void addChatMember(ChatMember chatMember) {
        chatMembers.add(chatMember);
    }

    @Override
    public void updateChatMember(ChatMember chatMember) {
        for (int i = 0; i < chatMembers.size(); i++) {
            if (chatMembers.get(i).getId().equals(chatMember.getId())) {
                chatMembers.set(i, chatMember);
                break;
            }
        }
    }

    @Override
    public void deleteChatMember(ChatMember chatMember) {
        chatMembers.removeIf(cm -> cm.getId().equals(chatMember.getId()));
    }

    @Override
    public List<ChatMember> findChatMembersByChatId(UUID id) {
        return chatMembers.stream().filter((m) -> m.getChatId().equals(id)).toList();
    }

    @Override
    public ChatMember findChatMemberById(UUID id) {
        for (ChatMember chatMember : chatMembers) {
            if (chatMember.getId().equals(id)) {
                return chatMember;
            }
        }
        return null;
    }

    @Override
    public List<ChatMember> findChatMembersByUserId(UUID userId) {
        List<ChatMember> result = new ArrayList<>();
        for (ChatMember chatMember : chatMembers) {
            if (chatMember.getUserId().equals(userId)) {
                result.add(chatMember);
            }
        }
        return result;
    }

    @Override
    public List<UUID> findChatIdsByChatMemberId(UUID chatMemberId) {
        List<UUID> chatIds = new ArrayList<>();
        for (ChatMember chatMember : chatMembers) {
            if (chatMember.getId().equals(chatMemberId)) {
                chatIds.add(chatMember.getChatId());
            }
        }
        return chatIds;
    }
}
