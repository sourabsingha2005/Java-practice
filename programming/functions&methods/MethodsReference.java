// # Java Methods Reference for DSA

import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashSet;

public class MethodsReference {

    public static void main(String[] args) {

        // =====================================
        // 1. MATH CLASS METHODS
        // =====================================

        int a = -10;
        int b = 20;

        System.out.println(Math.max(a, b));  
        // Returns the larger of two values. Output: 20

        System.out.println(Math.min(a, b));  
        // Returns the smaller of two values. Output: -10

        System.out.println(Math.abs(a));     
        // Returns the absolute (positive) value. Output: 10

        System.out.println(Math.sqrt(25));   
        // Returns the square root. Output: 5.0

        System.out.println(Math.pow(2, 3));  
        // Calculates power (2 raised to 3). Output: 8.0

        System.out.println(Math.round(4.6)); 
        // Rounds to the nearest integer. Output: 5

        System.out.println(Math.ceil(4.2));  
        // Rounds upward to the nearest integer. Output: 5.0

        System.out.println(Math.floor(4.8)); 
        // Rounds downward to the nearest integer. Output: 4.0


        // =====================================
        // 2. ARRAY METHODS
        // =====================================

        int[] arr = {5, 2, 8, 1, 3};

        System.out.println(arr.length);
        // Returns the number of elements in an array. Output: 5

        Arrays.sort(arr);
        // Sorts the array in ascending order.

        System.out.println(Arrays.toString(arr));
        // Converts an array into a readable string.
        // Output: [1, 2, 3, 5, 8]


        // =====================================
        // 3. STRING METHODS
        // =====================================

        String str = "Hello";

        System.out.println(str.length());
        // Returns the number of characters. Output: 5

        System.out.println(str.charAt(1));
        // Returns the character at the given index. Output: e

        System.out.println(str.equals("Hello"));
        // Compares two strings by their contents. Output: true

        System.out.println(str.equals("hello"));
        // Case-sensitive comparison. Output: false


        // =====================================
        // 4. ARRAYLIST METHODS
        // =====================================

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        // Adds an element to the ArrayList.

        list.add(20);
        // Adds another element.

        System.out.println(list);
        // Displays the ArrayList. Output: [10, 20]

        System.out.println(list.contains(10));
        // Checks whether an element exists. Output: true

        System.out.println(list.size());
        // Returns the number of elements. Output: 2

        list.remove(Integer.valueOf(10));
        // Removes the element with value 10.

        System.out.println(list);
        // Output: [20]


        // =====================================
        // 5. HASHSET METHODS
        // =====================================

        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        // Adds an element to the HashSet.

        set.add(20);
        // Adds another element.

        set.add(10);
        // Duplicate values are automatically ignored.

        System.out.println(set);
        // Displays unique elements. Output: [10, 20] (order may vary)

        System.out.println(set.contains(10));
        // Checks whether an element exists. Output: true

        set.remove(10);
        // Removes the specified element.

        System.out.println(set.size());
        // Returns the number of unique elements. Output: 1

        System.out.println(set.isEmpty());
        // Checks whether the HashSet is empty. Output: false


        // =====================================
        // 6. ADDITIONAL USEFUL METHODS
        // =====================================

        System.out.println("Java".toUpperCase());
        // Converts a string to uppercase. Output: JAVA

        System.out.println("JAVA".toLowerCase());
        // Converts a string to lowercase. Output: java

        System.out.println(" Hello ".trim());
        // Removes leading and trailing whitespace. Output: Hello

        System.out.println("Hello".substring(1, 4));
        // Extracts characters from index 1 to 3. Output: ell

    }
}


// ## Quick reminders

// - `Math.max()` and `Math.min()` compare two values.
// - `arr.length` is a property, not a method.
// - `str.length()` is a method.
// - `Arrays.sort()` modifies the original array.
// - `HashSet` stores unique elements and does not guarantee insertion order.
// - `String.equals()` compares string contents; don't use `==` for normal string-content comparison.
// - `ArrayList` allows duplicates, whereas `HashSet` does not.

// **Tip:** Keep this file as your Java DSA reference. Whenever you encounter an unfamiliar method while solving LeetCode problems, add it to this file with a small example.