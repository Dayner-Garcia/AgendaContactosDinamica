package Utils;

import java.util.regex.Pattern;

/**
 * Utility class for validating and normalizing user input, such as email addresses, phone numbers, and names.
 * This class cannot be instantiated.
 */
public final class Validators {
    private Validators() {}

    private static final Pattern EMAIL_RX = Pattern.compile(
            "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$",
            Pattern.CASE_INSENSITIVE
    );


    private static final Pattern PHONE_RX = Pattern.compile("^[+()\\-\\s\\d]{7,}$");

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_RX.matcher(email.trim()).matches();
    }

    public static boolean isValidPhone(String phone) {
        if (phone == null) return false;
        String trimmed = phone.trim();
        if (!PHONE_RX.matcher(trimmed).matches()) return false;
        long digits = trimmed.chars().filter(Character::isDigit).count();
        return digits >= 7; // mínimo razonable
    }

    public static String normalizeName(String name) {
        if (name == null) return null;
        return name.trim().replaceAll("\\s+", " ");
    }
}
