package day01;


public class Literals {

    public static void main(String[] args) {

        // 1. Integer Literals
        int decimal = 100;
        int binary = 0b1010;
        int octal = 012;
        int hexadecimal = 0xA;

        System.out.println("Integer Literals:");
        System.out.println(decimal);
        System.out.println(binary);
        System.out.println(octal);
        System.out.println(hexadecimal);

        // 2. Floating-Point Literals
        float floatValue = 10.5f;
        double doubleValue = 25.75;
        double scientific = 2.5e3;

        System.out.println("\nFloating-Point Literals:");
        System.out.println(floatValue);
        System.out.println(doubleValue);
        System.out.println(scientific);

        // 3. Character Literals
        char character = 'A';
        char digit = '7';
        char unicode = '\u0041';
        char newline = '\n';

        System.out.println("\nCharacter Literals:");
        System.out.println(character);
        System.out.println(digit);
        System.out.println(unicode);
        System.out.println("Hello" + newline + "Java");

        // 4. String Literals
        String name = "Java";
        String message = "Hello World";

        System.out.println("\nString Literals:");
        System.out.println(name);
        System.out.println(message);

        // 5. Boolean Literals
        boolean isJavaEasy = true;
        boolean isDifficult = false;

        System.out.println("\nBoolean Literals:");
        System.out.println(isJavaEasy);
        System.out.println(isDifficult);

        // 6. Null Literal
        String value = null;

        System.out.println("\nNull Literal:");
        System.out.println(value);

        // 7. Underscore in Numeric Literals
        int largeNumber = 1_000_000;
        double amount = 12_345.67;

        System.out.println("\nUnderscore Literals:");
        System.out.println(largeNumber);
        System.out.println(amount);
    }
}

