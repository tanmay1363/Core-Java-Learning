package day02;

public class AssociativityOfOperators {
    public static void main(String[] args) {

        // 1. Multiplication has higher precedence than addition
        int a = 10 + 5 * 2;
        System.out.println("Precedence (10 + 5 * 2): " + a);
        // Output: 20

        // 2. Parentheses have higher precedence
        int b = (10 + 5) * 2;
        System.out.println("Parentheses ((10 + 5) * 2): " + b);
        // Output: 30

        // 3. Left-to-right associativity
        int c = 20 / 5 * 2;
        System.out.println("Left Associativity (20 / 5 * 2): " + c);
        // Output: 8
        // Evaluated as (20 / 5) * 2

        // 4. Left-to-right associativity
        int d = 20 - 5 - 3;
        System.out.println("Left Associativity (20 - 5 - 3): " + d);
        // Output: 12
        // Evaluated as (20 - 5) - 3

        // 5. Right-to-left associativity
        int x, y, z;
        x = y = z = 10;

        System.out.println("Right Associativity:");
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("z = " + z);
        // Evaluated as x = (y = (z = 10))

        // 6. Increment operator precedence
        int p = 5;
        int q = ++p + 2;

        System.out.println("Pre-increment result: " + q);
        // Output: 8

        // 7. Post-increment
        int m = 5;
        int n = m++ + 2;

        System.out.println("Post-increment result: " + n);
        System.out.println("Value of m: " + m);
        // Output: 7 and 6 respectively
    }
}
