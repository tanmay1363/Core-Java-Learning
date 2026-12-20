package day02;

public class ResultingDataType {
    public static void main(String[] args) {

        byte b = 10;
        short s = 20;
        int i = 30;
        long l = 40L;
        float f = 10.5f;
        double d = 20.5;
        char c = 'A';

        // 1. byte + int = int
        int r1 = b + 5;
        System.out.println("byte + int = " + r1);

        // 2. short + int = int
        int r2 = s + i;
        System.out.println("short + int = " + r2);

        // 3. long + float = float
        float r3 = l + f;
        System.out.println("long + float = " + r3);

        // 4. int + float = float
        float r4 = i + f;
        System.out.println("int + float = " + r4);

        // 5. char + int = int
        int r5 = c + i;
        System.out.println("char + int = " + r5);

        // 6. char + short = int
        int r6 = c + s;
        System.out.println("char + short = " + r6);

        // 7. long + double = double
        double r7 = l + d;
        System.out.println("long + double = " + r7);

        // 8. float + double = double
        double r8 = f + d;
        System.out.println("float + double = " + r8);
    }

}
