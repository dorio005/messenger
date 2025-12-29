package ru.fevo.messenger.plugin;

public class PasswordValidator {
    public static boolean isValid(String password) {
        if (password.length() < 8 || password.length() > 60) {
            return false;
        }
        return true;
    }
}
