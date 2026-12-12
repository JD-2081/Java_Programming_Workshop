
// Collection Framework - Map Interface using HashMap

import java.util.*;

class HashMapDemo
{
    public static void main(String[] args)
    {
        // Create
        HashMap<Integer, String> hmap = new HashMap<>();

        hmap.put(1, "Devi");
        hmap.put(2, "Sai");
        hmap.put(3, "Teja");
        hmap.put(4, "Sree");

        System.out.println(hmap);

        // Read
        System.out.println("Read map values");

        for(Map.Entry<Integer, String> entry : hmap.entrySet())
        {
            System.out.println(entry.getKey() + "--->" + entry.getValue());
        }

        // Update
        hmap.put(3, "kkd");

        System.out.println("After Updation of Key 3: " + hmap.get(3));

        // Delete
        hmap.remove(1);

        System.out.println("After Deletion: " + hmap);
    }
}
