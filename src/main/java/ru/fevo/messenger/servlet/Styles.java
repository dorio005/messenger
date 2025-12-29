package ru.fevo.messenger.servlet;

public class Styles {
    protected static String getCommonStyles() {
        return """
            body {
                font-family: Arial, sans-serif;
                margin: 0;
                padding: 0;
                background-color: #f5f5f5;
                display: flex;
                justify-content: center;
                align-items: center;
                height: 100vh;
            }
            .container {
                background: white;
                padding: 20px;
                border-radius: 10px;
                box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
                width: 400px;
                text-align: center;
            }
            h1 {
                margin-bottom: 20px;
                color: #333;
            }
            input[type="text"],
            input[type="password"],
            input[type="email"] {
                width: 100%;
                padding: 10px;
                margin: 10px 0;
                border: 1px solid #ccc;
                border-radius: 5px;
            }
            button {
                padding: 10px;
                margin: 10px 0;
                border: none;
                border-radius: 5px;
                background-color: #007bff;
                color: white;
                cursor: pointer;
            }
            button:hover {
                background-color: #0056b3;
            }
            a {
                color: #007bff;
                text-decoration: none;
            }
            a:hover {
                text-decoration: underline;
            }
            .chat-list {
                list-style-type: none;
                padding: 0;
            }
            .chat-item {
                display: flex;
                align-items: center;
                padding: 15px;
                margin-bottom: 10px;
                border: 1px solid #ccc;
                border-radius: 10px;
                background-color: #fff;
                cursor: pointer;
                transition: background-color 0.3s ease;
            }
            .chat-item:hover {
                background-color: #f0f0f0;
            }
            .chat-item .avatar {
                width: 50px;
                height: 50px;
                background-color: #007bff;
                border-radius: 50%;
                margin-right: 15px;
                color: white;
                display: flex;
                align-items: center;
                justify-content: center;
                font-size: 20px;
            }
            .chat-item .chat-info {
                flex: 1;
            }
            .chat-item .chat-info h3 {
                margin: 0;
                font-size: 16px;
                color: #333;
            }
            .chat-item .chat-info p {
                margin: 0;
                font-size: 14px;
                color: #777;
            }
            .actions {
                margin-top: 20px;
            }
            .actions button {
                margin-right: 10px;
            }
            .actions .start-chat {
                background-color: #28a745;
            }
            .actions .logout {
                background-color: #dc3545;
            }
            .actions .start-chat:hover {
                background-color: #218838;
            }
            .actions .logout:hover {
                background-color: #c82333;
            }
            .chat-container {
                        display: flex;
                        flex-direction: column;
                        height: 100vh;
                        width: 100%;
                        max-width: 800px;
                        margin: 0 auto;
                        background-color: #fff;
                        border-radius: 10px;
                        box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
                    }
                    .chat-header {
                        display: flex;
                        justify-content: space-between;
                        align-items: center;
                        padding: 15px;
                        background-color: #007bff;
                        color: white;
                        border-top-left-radius: 10px;
                        border-top-right-radius: 10px;
                    }
                    .chat-header h2 {
                        margin: 0;
                        font-size: 18px;
                    }
                    .chat-header .back-button {
                        background: none;
                        border: none;
                        color: white;
                        font-size: 16px;
                        cursor: pointer;
                    }
                    .chat-header .user-menu {
                        position: relative;
                    }
                    .chat-header .user-menu button {
                        background: none;
                        border: none;
                        color: white;
                        font-size: 16px;
                        cursor: pointer;
                    }
                    .chat-header .user-menu ul {
                        position: absolute;
                        top: 100%;
                        right: 0;
                        background-color: white;
                        color: black;
                        list-style-type: none;
                        padding: 0;
                        margin: 0;
                        border: 1px solid #ccc;
                        border-radius: 5px;
                        display: none;
                        box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
                    }
                    .chat-header .user-menu:hover ul {
                        display: block;
                    }
                    .chat-header .user-menu ul li {
                        padding: 10px;
                        cursor: pointer;
                    }
                    .chat-header .user-menu ul li:hover {
                        background-color: #f0f0f0;
                    }
                    .chat-messages {
                        flex: 1;
                        overflow-y: auto;
                        padding: 15px;
                        background-color: #f9f9f9;
                    }
                    .message {
                        margin-bottom: 15px;
                        display: flex;
                        flex-direction: column;
                    }
                    .message.sent {
                        align-items: flex-end;
                    }
                    .message .content {
                        display: inline-block;
                        padding: 10px 15px;
                        border-radius: 10px;
                        background-color: #007bff;
                        color: white;
                        max-width: 60%;
                        word-wrap: break-word;
                    }
                    .message.sent .content {
                        background-color: #e0e0e0;
                        color: black;
                    }
                    .chat-input {
                        display: flex;
                        padding: 10px;
                        border-top: 1px solid #ccc;
                        background-color: #fff;
                        border-bottom-left-radius: 10px;
                        border-bottom-right-radius: 10px;
                    }
                    .chat-input messageInput {
                        flex: 1; /* Поле ввода занимает всю доступную ширину */
                        padding: 10px;
                        border: 1px solid #ccc;
                        border-radius: 20px;
                        margin-right: 10px;
                    }
                    .chat-input button {
                        padding: 10px 15px; /* Уменьшаем ширину кнопки */
                        border: none;
                        border-radius: 20px;
                        background-color: #007bff;
                        color: white;
                        cursor: pointer;
                        transition: background-color 0.3s ease; /* Добавляем плавный переход */
                    }
                    .chat-input button:hover {
                        background-color: #0056b3;
                    }
            """;
    }
}