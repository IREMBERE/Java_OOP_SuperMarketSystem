package AdditionalClasses;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class InputValidator {
    public static boolean isValidString(String input){
        return input !=null && !input.trim().isEmpty();
    }

    public static boolean isValidPositiveDouble(double value){
        return value>0;
    }
    public static boolean isValidPositiveInt(int value){
        return value>0;
    }
    public static boolean isValidPhone(String phone){
        return phone.matches("\\d{10}");
    }

    public static boolean isValidDouble(String input){
        try{
            Double.parseDouble(input);
            return true;
        }catch(NumberFormatException e){
            return false;
        }
    }

    public static boolean isValidInt(String input){
        try{
            Integer.parseInt(input);
            return true;
        }catch(NumberFormatException e){
            return false;
        }
    }

    public static boolean isValidCategory(String category){
        String[] validCategories = {"food", "beverage", "cleaning", "clothing", "electronics", "personalcare"};
        for(String cat : validCategories){
            if(cat.equalsIgnoreCase(category)) return true;
        }
        return false;
    }

    public static boolean isValidExpiryDate(String input) {
        String regex = "^\\d{4}-\\d{2}-\\d{2}$";
        if (input == null || !input.matches(regex)) {
            return false;
        }
        try {
            LocalDate.parse(input, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean isValidBoolean(String input){
        return "yes".equalsIgnoreCase(input) || "no".equalsIgnoreCase(input) || "true".equalsIgnoreCase(input) || "false".equalsIgnoreCase(input);
    }

    public static boolean toBoolean(String input){
        return "yes".equalsIgnoreCase(input) || "true".equalsIgnoreCase(input);
    }
}
