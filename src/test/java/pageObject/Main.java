package pageObject;

public class Main {
    public static void main(String[] args) {
        String a = "Hello";
        String b = "World";

        System.out.println("Before Swap: a = " + a + ", b = " + b);

        // Step 1: Concatenate both strings
        a = a + b;   // a = "HelloWorld"

        // Step 2: Extract original a
        b = a.substring(0, a.length() - b.length());  // b = "Hello"

        // Step 3: Extract original b
        a = a.substring(b.length());  // a = "World"

        System.out.println("After Swap: a = " + a + ", b = " + b);
    }
}
