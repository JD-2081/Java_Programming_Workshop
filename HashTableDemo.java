
// Collection Framework - Hashtable Demo

import java.util.*;

class HashTableDemo
{
    public static void main(String[] args)
    {
        // Create
        Hashtable<Integer, String> ht = new Hashtable<>();

        ht.put(1, "kavya");
        ht.put(2, "Ramya");
        ht.put(3, "Devi");
        ht.put(4, "Mani");

        System.out.println(ht);

        // Read
        System.out.println("Read the value at key 1: " + ht.get(1));

        // Update
        System.out.println("Update: " + ht.put(3, "KKR"));
        System.out.println("After Updation: " + ht);

        // Delete
        System.out.println("Delete key 2: " + ht.remove(2));
        System.out.println("After Deletion: " + ht);
    }
}
