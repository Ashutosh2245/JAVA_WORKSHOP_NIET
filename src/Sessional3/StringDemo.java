package Sessional3;
public class StringDemo {
    public static void stringOperations() {
        String str = "JavaProgramming";

        System.out.println("\nString Operations-->");
        System.out.println("Original String: " + str);
        System.out.println("Length: " + str.length());
        System.out.println("Character at index 4: " + str.charAt(4));
        System.out.println("Substring (0,4): " + str.substring(0, 4));
        System.out.println("Equals 'JavaProgramming'? " + str.equals("JavaProgramming"));
        System.out.println("Replace 'a' with '@': " + str.replace('a', '@'));
    }
    public static void demonstrateImmutability() {
        String original = "Hello";
        String modified = original.concat(" World");

        System.out.println("\nString Immutability-->");
        System.out.println("Original String: " + original);
        System.out.println("After concatenation: " + modified);
        System.out.println("Are both same objects ? " + (original == modified)); // false shows immutability
    }
    public static void stringBufferDemo() {
        StringBuffer sb = new StringBuffer("Hello");

        System.out.println("\nStringBuffer Mutability--->");
        System.out.println("Original: " + sb);

        sb.append(" World");
        System.out.println("After append: " + sb);

        sb.insert(6, "Java ");
        System.out.println("After insert: " + sb);

        sb.reverse();
        System.out.println("After reverse: " + sb);

        sb.delete(0, 5);
        System.out.println("After delete(0,5): " + sb);
    }

    public static void stringBuilderDemo() {
        StringBuilder sb = new StringBuilder("Mutable");

        System.out.println("\nStringBuilder Mutability--->");
        System.out.println("Original: " + sb);

        sb.append(" String");
        System.out.println("After append: " + sb);

        sb.replace(0, 7, "Changed");
        System.out.println("After replace: " + sb);

        sb.reverse();
        System.out.println("After reverse: " + sb);
    }

    public static void main(String[] args) {
        demonstrateImmutability();
        stringOperations();
        stringBufferDemo();
        stringBuilderDemo();
    }
}
