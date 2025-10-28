package lk.school.ecole.validation;

import javax.swing.JOptionPane;

public class Validator {

    public static Boolean ValidEmail(String value) {
        if (value.isBlank()) {
            JOptionPane.showMessageDialog(null,
                    "Please enter your email.",
                    "Email Validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        } else if (!value.matches(Validation.EMAIL.validate())) {
            JOptionPane.showMessageDialog(null,
                    "Please enter a valid email",
                    "Email Validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    public static boolean ValidMobile(String value) {
        if (value.isBlank()) {
            JOptionPane.showMessageDialog(null, "Please enter your mobile number",
                    "Mobile verification",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        } else if (!value.matches(Validation.MOBILE.validate())) {
            JOptionPane.showMessageDialog(null,
                    "Enter a valid phone number",
                    "Mobile Validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    public static boolean Selector(int value) {
        if (value == 0) {
            JOptionPane.showMessageDialog(null,
                    "Please select valid option",
                    "Validation Validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
