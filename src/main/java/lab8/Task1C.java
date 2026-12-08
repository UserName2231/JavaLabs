package lab8;

public class Task1C {
    public static void main(String[] args) {
        String password = "StrongPass_123";

        System.out.println("=== Через String (Regex) ===");
        String regex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*_).{10,}$";
        boolean isStrongStr = password.matches(regex);
        System.out.println("Пароль \"" + password + "\" надежный? " + isStrongStr);

        System.out.println("\n=== Через Stream ===");
        boolean isStrongStream = password.length() >= 10 &&
                password.chars().anyMatch(Character::isDigit) &&
                password.chars().anyMatch(Character::isLowerCase) &&
                password.chars().anyMatch(Character::isUpperCase) &&
                password.chars().allMatch(c -> Character.isLetterOrDigit(c) || c == '_');
        System.out.println("Пароль \"" + password + "\" надежный? " + isStrongStream);
    }
}