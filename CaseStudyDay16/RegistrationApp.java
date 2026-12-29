package CaseStudyDay16;

import java.util.Objects;
class InvalidRegistrationException extends RuntimeException{

    public InvalidRegistrationException(String message){
        super(message);;
    }
}

public class RegistrationApp{
    public static void register(String name, String ageText){
        Objects.requireNonNull(name, "name must not be null");

        if (name.isBlank()) {
            throw new InvalidRegistrationException("Name must not be blank");
        }

        int age = Integer.parseInt(ageText);
        if (age < 18 || age > 60) {
            throw new InvalidRegistrationException("age must be between 18 and 60 but it is " + age);
        }

        System.out.println("registered: " + name + " (" + age + ")");
    }

    public static void main(String args[]){
        String[][] entries = {
            {"Anita", "22"},
            {" ", "25"},
            {"Bharath", "abc"},
            {null, "30"},
            {"Divya", "70"}
        };
        for (String[] entry : entries) {
            String name = entry[0];
            String ageText = entry[1];

            try {
                register(name, ageText);
            } catch (InvalidRegistrationException e) {
                System.out.println("invalid: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("age is not a number: " + ageText);
            } catch (NullPointerException e) {
                System.out.println("missing: " + e.getMessage());
            } finally {
                System.out.println("--");
            }
    }
    
    }
}