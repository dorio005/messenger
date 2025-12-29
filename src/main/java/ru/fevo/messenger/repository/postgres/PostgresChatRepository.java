package ru.fevo.messenger.repository.postgres;

import ru.fevo.messenger.model.Chat;
import ru.fevo.messenger.model.ChatType;
import ru.fevo.messenger.repository.ChatRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class PostgresChatRepository extends PostgresRepository implements ChatRepository {

    @Override
    public void addChat(Chat chat) {
        String sql = "INSERT INTO chats (id, name, type) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, chat.getId());
            stmt.setString(2, chat.getName());
            stmt.setString(3, chat.getType().name());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to add chat", e);
        }
    }

    @Override
    public void updateChat(Chat chat) {
        String sql = "UPDATE chats SET name = ?, type = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, chat.getName());
            stmt.setString(2, chat.getType().name());
            stmt.setObject(3, chat.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update chat", e);
        }
    }

    @Override
    public void deleteChat(Chat chat) {
        String sql = "DELETE FROM chats WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, chat.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete chat", e);
        }
    }

    @Override
    public Chat findChatById(UUID id) {
        String sql = "SELECT * FROM chats WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Chat(
                        (UUID) rs.getObject("id"),
                        rs.getString("name"),
                        ChatType.valueOf(rs.getString("type"))
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find chat by id", e);
        }
        return null;
    }

    @Override
    public Chat findChatByName(String chatName) {
        String sql = "SELECT * FROM chats WHERE name = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, chatName);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Chat(
                        (UUID) rs.getObject("id"),
                        rs.getString("name"),
                        ChatType.valueOf(rs.getString("type"))
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find chat by name", e);
        }
        return null;
    }

    @Override
    public Chat findChatBySenderIdAndTargetId(UUID senderId, UUID targetId) {
        // Реализация поиска чата между двумя пользователями
        return null;
    }
}