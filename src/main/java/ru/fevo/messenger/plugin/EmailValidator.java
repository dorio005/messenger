package ru.fevo.messenger.plugin;

public class EmailValidator {
    public static boolean isValid(String email) {
        if (!Character.isAlphabetic(email.charAt(0)) || !Character.isAlphabetic(email.charAt(email.length() - 1))) {
            return false;
        }
        char[] emailChars = email.toCharArray();
        for (char emailChar : emailChars) {
            if (!Character.isAlphabetic(emailChar) && !Character.isDigit(emailChar) && emailChar != '.' && emailChar != '@' && emailChar != '_') {
                return false;
            }
        }
        return true;
    }
}
