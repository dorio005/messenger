package ru.fevo.messenger.plugin;

public class UsernameValidator {
    public static boolean isValid(String username) {
        if (username.length() < 8 || username.length() > 20) {
            return false;
        }
        for (char aChar : username.toCharArray()) {
            if (!Character.isAlphabetic(aChar)) {
                return false;
            }
        }
        return true;
    }
}
