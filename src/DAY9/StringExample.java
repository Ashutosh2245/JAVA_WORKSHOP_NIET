package DAY9;
public class StringExample {
    public static void main(String[] args) {
        String s1 = "Kanpur";
        String s2 = "kanpur";
        System.out.println(s1.equals(s2));
        System.out.println(s1.equalsIgnoreCase(s2));
        String s3 = "Ashutosh ";
        System.out.println(s3.toLowerCase());
        System.out.println(s3.toUpperCase());
        System.out.println(s3.trim());
        System.out.println(s3.concat(s2));
        System.out.println(s1==s2);
        System.out.println(s1.compareTo(s2));
        System.out.println(s2.compareTo(s3));
        String s4 = new String("Ram").intern();
        System.out.println(s3==s4);

        String s5 = "Java is a programming lang.";
        System.out.println(s5.startsWith("Java"));
        System.out.println("Java".length());
        System.out.println(s5.length());
        System.out.println(s5.endsWith("lang."));

        int a = 10;
        System.out.println(a+10);
        String s6 = String.valueOf(a);
        System.out.println(s6+10);

        String s7 = String.join(" ","Ashutosh","Kumar");
        System.out.println(s7);

        String fname = "Ashu";
        String lname = "Kumar";
        String result = String.join(" ","Hello",fname, lname);
        System.out.println(result);
        String s8 = "Ashutosh Kumar";
        System.out.println(s8.substring(3,8));
        System.out.println(s8.substring(3));

    }
}
