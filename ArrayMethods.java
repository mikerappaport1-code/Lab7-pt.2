import java.util.Arrays;

/**
 * ArrayMethods class provides various utility methods for array manipulation
 * 
 * @author Michael Rappaport
 * @version 1.0
 * @since April 19, 2026
 */
public class ArrayMethods {
    // Instance variable
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};
    
    /**
     * Counts the number of elements in myArray using enhanced for loop
     * @return the count of elements
     */
    public int count() {
        int counter = 0;
        for (int num : myArray) {
            counter++;
        }
        return counter;
    }
    
    /**
     * Calculates the sum of all elements in myArray
     * @return the sum of all elements
     */
    public int sum() {
        int total = 0;
        for (int num : myArray) {
            total += num;
        }
        return total;
    }
    
    /**
     * Calculates the average of all elements in myArray
     * @return the average as a double
     */
    public double average() {
        return (double) sum() / count();
    }
    
    /**
     * Finds the maximum value in myArray
     * @return the largest integer in the array
     */
    public int findMax() {
        int max = myArray[0];
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > max) {
                max = myArray[i];
            }
        }
        return max;
    }
    
    /**
     * Finds the index of the maximum value in myArray
     * @return the index of the largest integer
     */
    public int findIndexOfMax() {
        int maxIndex = 0;
        int max = myArray[0];
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > max) {
                max = myArray[i];
                maxIndex = i;
            }
        }
        return maxIndex;
    }
    
    /**
     * Finds the last (rightmost) occurrence of a key value
     * @param key the value to search for
     * @return the index of the last occurrence, or -1 if not found
     */
    public int findLast(int key) {
        for (int i = myArray.length - 1; i >= 0; i--) {
            if (myArray[i] == key) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Finds all occurrences of a key value in myArray
     * @param key the value to search for
     * @return an array containing indices of all occurrences
     */
    public int[] findAll(int key) {
        // First pass: count occurrences
        int count = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key) {
                count++;
            }
        }
        
        // Create array of appropriate size
        int[] result = new int[count];
        
        // Second pass: fill the result array
        int index = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key) {
                result[index] = i;
                index++;
            }
        }
        
        return result;
    }
    
    /**
     * Gets the myArray instance variable
     * @return the myArray array
     */
    public int[] getArray() {
        return myArray;
    }
    
    /**
     * Creates a copy of myArray using Arrays.copyOf()
     * @return a copy of myArray
     */
    public int[] copyArray() {
        return Arrays.copyOf(myArray, myArray.length);
    }
    
    /**
     * Reverses the order of elements in the input array
     * @param inArray the array to reverse
     * @return a new reversed array
     */
    public int[] reverseArray(int[] inArray) {
        int[] newArray = new int[inArray.length];
        
        // Copy from right to left of inArray to left to right of newArray
        for (int i = 0; i < inArray.length; i++) {
            newArray[i] = inArray[inArray.length - 1 - i];
        }
        
        return newArray;
    }
    
    /**
     * Prints an int array, nicely formatted
     * @param inArray int array to print
     */
    public void print(int[] inArray) {
        System.out.print("{");
        int i;
        // print elements before the last, separated by commas
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        // print last element. Careful here to handle length 0
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }
}