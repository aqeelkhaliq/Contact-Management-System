package P1;

public class DataValidator {
    
    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty() && name.length() >= 2;
    }
    
    public static boolean isValidPhone(String phone) {
        if (phone == null) return false;
        // Allow both with and without dashes
        String cleanPhone = phone.replaceAll("[^\\d]", "");
        return cleanPhone.matches("\\d{11}") && cleanPhone.startsWith("03");
    }
    
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return true; // Email is optional
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return email.matches(emailRegex);
    }
    
    public static String formatPhone(String phone) {
        if (phone == null) return "";
        phone = phone.replaceAll("[^\\d]", "");
        if (phone.length() == 11 && phone.startsWith("03")) {
            return phone.substring(0, 4) + "-" + phone.substring(4, 7) + "-" + phone.substring(7);
        }
        return phone;
    }
    
    // FIXED: Add proper validatePhone method
    public static boolean validatePhone(String phone) {
        return isValidPhone(phone);
    }
}