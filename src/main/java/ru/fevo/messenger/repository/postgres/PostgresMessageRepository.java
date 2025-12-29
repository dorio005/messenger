package ru.fevo.messenger.repository.postgres;

import ru.fevo.messenger.model.Message;
import ru.fevo.messenger.repository.MessageRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PostgresMessageRepository extends PostgresRepository implements MessageRepository {

    @Override
    public void addMessage(Message msg) {
        String sql = "INSERT INTO messages (id, chat_id, sender_id, text, sent_at) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, msg.getId());
            stmt.setObject(2, msg.getChatId());
            stmt.setObject(3, msg.getSenderId());
            stmt.setString(4, msg.getText());
            stmt.setObject(5, msg.getSentAt());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to add message", e);
        }
    }

    @Override
    public void updateMessage(Message msg) {
        String sql = "UPDATE messages SET text = ?, sent_at = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, msg.getText());
            stmt.setObject(2, msg.getSentAt());
            stmt.setObject(3, msg.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update message", e);
        }
    }

    @Override
    public void deleteMessage(Message msg) {
        String sql = "DELETE FROM messages WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, msg.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete message", e);
        }
    }

    @Override
    public Message findMessageById(UUID id) {
        String sql = "SELECT * FROM messages WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Message(
                        (UUID) rs.getObject("id"),
                        (UUID) rs.getObject("chat_id"),
                        (UUID) rs.getObject("sender_id"),
                        rs.getString("text"),
                        rs.getObject("sent_at", LocalDateTime.class)
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find message by id", e);
        }
        return null;
    }

    @Override
    public List<Message> findMessagesByChatId(UUID chatId) {
        String sql = "SELECT * FROM messages WHERE chat_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, chatId);
            ResultSet rs = stmt.executeQuery();
            List<Message> messages = new ArrayList<>();
            while (rs.next()) {
                messages.add(new Message(
                        (UUID) rs.getObject("id"),
                        (UUID) rs.getObject("chat_id"),
                        (UUID) rs.getObject("sender_id"),
                        rs.getString("text"),
                        rs.getObject("sent_at", LocalDateTime.class)
                ));
            }
            return messages;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find messages by chat id", e);
        }
    }

    @Override
    public List<Message> findMessagesBySenderId(UUID senderId) {
        String sql = "SELECT * FROM messages WHERE sender_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, senderId);
            ResultSet rs = stmt.executeQuery();
            List<Message> messages = new ArrayList<>();
            while (rs.next()) {
                messages.add(new Message(
                        (UUID) rs.getObject("id"),
                        (UUID) rs.getObject("chat_id"),
                        (UUID) rs.getObject("sender_id"),
                        rs.getString("text"),
                        rs.getObject("sent_at", LocalDateTime.class)
                ));
            }
            return messages;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find messages by sender id", e);
        }
    }

    @Override
    public List<Message> findMessagesBySenderIdAndChatId(UUID senderId, UUID chatId) {
        String sql = "SELECT * FROM messages WHERE sender_id = ? AND chat_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setObject(1, senderId);
            stmt.setObject(2, chatId);
            ResultSet rs = stmt.executeQuery();
            List<Message> messages = new ArrayList<>();
            while (rs.next()) {
                messages.add(new Message(
                        (UUID) rs.getObject("id"),
                        (UUID) rs.getObject("chat_id"),
                        (UUID) rs.getObject("sender_id"),
                        rs.getString("text"),
                        rs.getObject("sent_at", LocalDateTime.class)
                ));
            }
            return messages;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find messages by sender id and chat id", e);
        }
    }
}