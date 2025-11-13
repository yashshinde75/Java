public class StringMethodsDemo {
    public static void main(String[] args) {
        String mainString = "  Hello Java World  ";
        String anotherString = "hello java world";
        String caseSensitiveString = "HELLO JAVA WORLD";
        String stringForCompare = "Apple";
        String stringForCompare2 = "Banana";

        
        // 1. length()
        System.out.println("1. Length of mainString: " + mainString.length());

        // 2. charAt(int index)
        System.out.println("2. Character at index 7: " + mainString.charAt(7));

        // 3. concat(String anotherString)
        String combinedString = mainString.concat("!");
        System.out.println("3. Concatenated String: '" + combinedString + "'");

        // 4. substring(int beginIndex)
        System.out.println("4. Substring from index 9: '" + mainString.substring(9) + "'");

        // 5. compareTo()
        // Compares strings lexicographically (alphabetically) based on their Unicode values.
        // Returns 0 if the strings are equal.
        // Returns a negative number if the current string comes before the other string.
        // Returns a positive number if the current string comes after the other string.
        // This method is primarily used for sorting.
        System.out.println("5. Comparing '" + stringForCompare + "' to '" + stringForCompare2 + "': " + stringForCompare.compareTo(stringForCompare2));

        // 6. compareToIgnoreCase()
        // Compares strings lexicographically, ignoring case differences.
        // Returns 0 if the strings are equal when case is disregarded.
        // Returns a negative or positive number based on their alphabetical order, without considering case.
        // Useful for case-insensitive sorting and comparisons.
        System.out.println("6. Comparing 'Hello' to 'hello' (ignoring case): " + "Hello".compareToIgnoreCase("hello"));

        // 7. equals(Object another)
        // Compares the content of two strings for equality.
        // Returns true if the characters are the same, otherwise false.
        // This is the correct way to check if two strings have the same value.
        // Use this method instead of the '==' operator for value comparison.
        System.out.println("7. Does 'Hello' equal 'hello'? " + "Hello".equals("hello"));

        // 8. equalsIgnoreCase(String anotherString)
        // Compares the content of two strings for equality, ignoring case differences.
        // Returns true if the characters are the same when case is disregarded, otherwise false.
        // Useful for case-insensitive comparisons, such as validating user input.
        System.out.println("8. Does 'Hello' equal 'hello' (ignoring case)? " + "Hello".equalsIgnoreCase("hello"));
        
        // 9. indexOf(String str)
        System.out.println("9. Index of 'o': " + mainString.indexOf("o"));

        // 10. lastIndexOf(String str)
        System.out.println("10. Last index of 'o': " + mainString.lastIndexOf("o"));

        // 11. replace(char oldChar, char newChar)
        String replacedString = mainString.replace('o', 'a');
        System.out.println("11. String with 'o' replaced by 'a': '" + replacedString + "'");

        // 12. toUpperCase()
        System.out.println("12. Uppercase string: '" + mainString.toUpperCase() + "'");

        // 13. trim()
        System.out.println("13. Trimmed string: '" + mainString.trim() + "'");
    }
}