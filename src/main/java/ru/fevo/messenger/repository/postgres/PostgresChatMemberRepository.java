package ru.fevo.messenger.repository.postgres;

import ru.fevo.messenger.model.ChatMember;
import ru.fevo.messenger.repository.ChatMemberRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PostgresChatMemberRepository extends PostgresRepository implements ChatMemberRepository {

    @Override
    public void addChatMember(ChatMember chatMember) {
        String sql = "INSERT INTO chat_members (id, chat_id, user_id, is_banned) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, chatMember.getId());
            stmt.setObject(2, chatMember.getChatId());
            stmt.setObject(3, chatMember.getUserId());
            stmt.setBoolean(4, chatMember.getBanned());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to add chat member", e);
        }
    }

    @Override
    public void updateChatMember(ChatMember chatMember) {
        String sql = "UPDATE chat_members SET is_banned = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBoolean(1, chatMember.getBanned());
            stmt.setObject(2, chatMember.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update chat member", e);
        }
    }

    @Override
    public void deleteChatMember(ChatMember chatMember) {
        String sql = "DELETE FROM chat_members WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, chatMember.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete chat member", e);
        }
    }

    @Override
    public ChatMember findChatMemberById(UUID id) {
        String sql = "SELECT * FROM chat_members WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new ChatMember(
                        (UUID) rs.getObject("id"),
                        (UUID) rs.getObject("chat_id"),
                        (UUID) rs.getObject("user_id"),
                        rs.getBoolean("is_banned")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find chat member by id", e);
        }
        return null;
    }

    @Override
    public List<ChatMember> findChatMembersByChatId(UUID chatId) {
        String sql = "SELECT * FROM chat_members WHERE chat_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, chatId);
            ResultSet rs = stmt.executeQuery();
            List<ChatMember> chatMembers = new ArrayList<>();
            while (rs.next()) {
                chatMembers.add(new ChatMember(
                        (UUID) rs.getObject("id"),
                        (UUID) rs.getObject("chat_id"),
                        (UUID) rs.getObject("user_id"),
                        rs.getBoolean("is_banned")
                ));
            }
            return chatMembers;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find chat members by chat id", e);
        }
    }

    @Override
    public List<ChatMember> findChatMembersByUserId(UUID userId) {
        String sql = "SELECT * FROM chat_members WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, userId);
            ResultSet rs = stmt.executeQuery();
            List<ChatMember> chatMembers = new ArrayList<>();
            while (rs.next()) {
                chatMembers.add(new ChatMember(
                        (UUID) rs.getObject("id"),
                        (UUID) rs.getObject("chat_id"),
                        (UUID) rs.getObject("user_id"),
                        rs.getBoolean("is_banned")
                ));
            }
            return chatMembers;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find chat members by user id", e);
        }
    }

    @Override
    public List<UUID> findChatIdsByChatMemberId(UUID chatMemberId) {
        String sql = "SELECT chat_id FROM chat_members WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, chatMemberId);
            ResultSet rs = stmt.executeQuery();
            List<UUID> chatIds = new ArrayList<>();
            while (rs.next()) {
                chatIds.add((UUID) rs.getObject("chat_id"));
            }
            return chatIds;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find chat ids by chat member id", e);
        }
    }
}