
// Frequently occurring character of a given string

import java.io.*;
import java.util.*;

class MostFrequentchar {
    public static void main(String args[]) {

        String str = "java programming";

        int fre[] = new int[256];
        int max = 0;
        char result = ' ';

        for (int i = 0; i < str.length(); i++) {

            fre[str.charAt(i)]++;

            if (fre[str.charAt(i)] > max) {
                max = fre[str.charAt(i)];
                result = str.charAt(i);
            }
        }

        System.out.println("Most Frequently occurred character is: " + result);
        System.out.println("Frequency: " + max);
    }
}
