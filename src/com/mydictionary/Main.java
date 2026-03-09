/**
 *  Java program to demonstrate Dictionary class.
 */
package com.mydictionary;

import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Hashtable;

/**
 *  Main class.
 */
public class Main {

    // Entry point for JVM.
    public static void main(String[] args) {

        // Creating dictionary object.
        Dictionary myDictionary = new Hashtable();

        // Adding elements to myDictionary.
        myDictionary.put("Bucket", "Eimer");
        myDictionary.put("Kettle", "Wasserkocher");
        myDictionary.put("Pan", "Pfane");
        myDictionary.put("Mug", "Becher");
        myDictionary.put("Plate", "Tale");

        // Printing elements of myDictionary to console.
        for (Enumeration e = myDictionary.keys(); e.hasMoreElements(); ) {

            String keyValue = e.nextElement().toString();
            System.out.println(keyValue + " = " + myDictionary.get(keyValue));

        }
    }
}