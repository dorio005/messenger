package ru.fevo.messenger.repository;

import ru.fevo.messenger.model.ChatMember;

import java.util.List;
import java.util.UUID;

public interface ChatMemberRepository {
    void addChatMember(ChatMember chatMember);

    void updateChatMember(ChatMember chatMember);

    void deleteChatMember(ChatMember chatMember);

    ChatMember findChatMemberById(UUID id);

    List<ChatMember> findChatMembersByChatId(UUID id);

    List<ChatMember> findChatMembersByUserId(UUID userId);

    List<UUID> findChatIdsByChatMemberId(UUID chatMemberId);
}
