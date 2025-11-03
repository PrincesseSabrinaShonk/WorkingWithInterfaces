package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Person> myFamily = new ArrayList<Person>();   // Create an ArrayList to store Person object

        // Add Person objects to the list (firstName, lastName, age)
        myFamily.add(new Person("Kina", "S", 28));
        myFamily.add(new Person("Zachary", "Westly", 31));
        myFamily.add(new Person("Elisha", "Aslan", 14));
        myFamily.add(new Person("Ian", "Aus", 16));
        myFamily.add(new Person("Zephaniah", "Hughes", 9));
        myFamily.add(new Person("Ezra", "Aiden", 17));
        myFamily.add(new Person("Kina","S",28));



             // Display the list before sorting
            System.out.println("\nBefore sorting:");
            for (Person person : myFamily) {
                System.out.println(person);
            }
                Collections.sort(myFamily);
            // Sort the list using the Comparable interface implemented in Person
            // This will sort alphabetically by last name because of compareTo()

                // Display the list after sorting
              System.out.println("\nAfter sorting by last name:");
               for (Person person : myFamily) {
                   System.out.println(person);
            }
        }
    }