package Sessional3;
import java.util.*;
public class UniqueStudentsName {
    public static void main(String[] args) {
        HashSet<String> studentNames = new HashSet<>();

        studentNames.add("Ashutosh");
        studentNames.add("Aditya");
        studentNames.add("Chandan");
        studentNames.add("Aryan");
        studentNames.add("Abhineet");

        System.out.println("List of unique student names:");
        for (String name : studentNames) {
            System.out.println(name);
        }

        System.out.println("\nTrying to add 'Aditya' again:");
        boolean added = studentNames.add("Aditya");
        if (!added) {
            System.out.println("'Aditya' is already in the HashSet. Duplicate not added.");
        }
    }
}

