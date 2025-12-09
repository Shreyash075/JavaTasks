package session2;

import java.util.ArrayList;

public class List_Collection {
    public static void main(String[] args) {

        // Create an ArrayList of strings
        ArrayList<String> names = new ArrayList<>();

        // Add five names
        names.add("Samuel");
        names.add("John");
        names.add("suuujohnta");
        names.add("Sophia");
        names.add("Michael");
        names.add("Sarah");

        // Iterate using foreach and print names starting with 'S'
        for (String name : names) {
            if (name.startsWith("S")||name.startsWith("s")) {
                System.out.println(name);
            }
        }
    }
}

