package Horses;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JTextField;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 * <pre>
 * Class         Validation
 * File          Validation.java
 * Description   Provides boolean methods for validating horse-related data 
 *               inputs using regular expressions and range checks.
 * Project       Horse Breeds Quiz
 * Platform      jdk 25; NetBeans IDE 28; PC Windows 11
 * Course        CS 142, Winter 2026, Edmonds College
 * Date          2/16/2026
 * History log   2/16/2026 
 * @author       <!>Young Min Kim<!>
 * @version      1.0.0
 * @see          java.util.regex.Matcher
 * @see          java.util.regex.Pattern
 * </pre>
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class Validation 
{
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        isDouble()
     * Description   Validates that the provided string represents a valid 
     *               double-precision floating-point number.
     * @param        fieldValue String 
     * @return       boolean 
     * @author       <!>Young Min Kim<!>
     * Date          2/11/2026
     * History log   2/16/2026 
     * </pre>
     * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isDouble(String fieldValue) 
    {
        Pattern pat = Pattern.compile("\\d+(\\.\\d+)?");
        Matcher mat = pat.matcher(fieldValue);
        return mat.matches();
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        isDouble() - Overloaded
     * Description   Validates that a double value is entered and falls within 
     *               a specific numeric range.
     * @param        fieldValue String 
     * @param        lower double 
     * @param        upper double 
     * @return       boolean 
     * @author       <!>Young Min Kim<!>
     * Date          2/11/2026
     * History log   2/11/2026 
     * </pre>
     * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isDouble(String fieldValue, double lower, double upper) 
    {
        boolean result = true;
        if (isDouble(fieldValue)) 
        {
            try 
            {
                double num = Double.parseDouble(fieldValue);
                if (num < lower || num > upper) 
                {
                    result = false;
                }
            } 
            catch (NumberFormatException ex) 
            {
                result = false;
            }
        } 
        else 
        {
            result = false;
        }
        return result;
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        isInteger()
     * Description   Validates that the entered string value is a positive 
     *               integer using regular expressions.
     * @param        fieldValue String 
     * @return       boolean 
     * @author       <!>Young Min Kim<!>
     * Date          2/11/2026
     * History log   2/11/2026 
     * </pre>
     * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isInteger(String fieldValue) 
    {
        Pattern pat = Pattern.compile("\\d+");
        Matcher mat = pat.matcher(fieldValue);
        return mat.matches();
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        isInteger() - Overloaded
     * Description   Validates that an integer value is within a specific 
     *               numeric range (inclusive).
     * @param        fieldValue String
     * @param        lower int 
     * @param        upper int 
     * @return       boolean 
     * @author       <!>Young Min Kim<!>
     * Date          2/11/2026
     * History log   2/11/2026 
     * </pre>
     * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isInteger(String fieldValue, int lower, int upper) 
    {
        boolean result = true;
        if (isInteger(fieldValue)) 
        {
            try 
            {
                int num = Integer.parseInt(fieldValue);
                if (num < lower || num > upper) 
                {
                    result = false;
                }
            } 
            catch (NumberFormatException ex) 
            {
                result = false;
            }
        } 
        else 
        {
            result = false;
        }
        return result;
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        isEmpty
     * Description   Checks if a JTextField component is empty, contains only 
     *               whitespace, or is null.
     * @param        fieldValue JTextField 
     * @return       boolean 
     * @author       <!>Young Min Kim<!>
     * Date          2/11/2026
     * History log   2/11/2026 
     * </pre>
     * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isEmpty(JTextField fieldValue) 
    {
        String input = fieldValue.getText();
        return (input == null || input.trim().isEmpty());
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method        isValidName()
     * Description   Validates that a string matches a valid Horse Breed name 
     *               format with length constraints (2-40 characters).
     * @param        input String 
     * @return       boolean 
     * @author       <!>Young Min Kim<!>
     * Date          2/11/2026
     * History log   2/11/2026 
     * </pre>
     * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isValidName(String input) 
    {
        final short MAX_LENGTH = 40;
        final short MIN_LENGTH = 2;

        // Pattern allows letters, spaces, dots, apostrophes, and hyphens
        Pattern pat = Pattern.compile("^[a-zA-Z\\s\\.\\-\\']{2,40}$");
        Matcher mat = pat.matcher(input);
        return mat.matches() && input.length() <= MAX_LENGTH && input.length() >= MIN_LENGTH;
    }
}