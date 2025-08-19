//  Difference: Arrays vs ArrayLists


import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Arrays are fixed in size and must be declared with a specific length.
        int[] numbersArray = new int[3]; // This array can only hold 5 integers
        numbersArray[0] = 10;
        numbersArray[1] = 20;
        numbersArray[2] = 30;
        numbersArray[3] = 40;
        numbersArray[4] = 50;
        
        
        System.out.println("Array Elements:");
        for (int i = 0; i < numbersArray.length; i++) {
            System.out.println(numbersArray[i]);
        }
        
       
        // ArrayLists are resizable and belong to the Collections framework.
        ArrayList<Integer> numbersList = new ArrayList<>();
        
        // We don’t need to specify the size beforehand.
        numbersList.add(10);
        numbersList.add(20);
        numbersList.add(30);
        numbersList.add(40);
        numbersList.add(50);
        
        System.out.println("\nArrayList Elements:");
        for (int num : numbersList) {
            System.out.println(num);
        }
        
        // Demonstrating built-in methods
        // This removes the element at index 1 (value 20)
        numbersList.remove(1); 
        System.out.println("\nArrayList after removing index 1:");
        for (int num : numbersList) {
            System.out.println(num);
        }
        
        // Another difference: arrays can store primitives directly
        // ArrayLists require wrapper classes (e.g., Integer instead of int).
    }
}