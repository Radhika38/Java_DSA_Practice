// 5️⃣ Linear Search

// Check whether a given element exists in the array or not.

// 📌 Output should be:

// “Element found”

// “Element not found”
package DSA.DAY3;

public class LinearSearch {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};
        int target = 30;   // element to search
        boolean found = false;

        for (int num : arr) {  // traverse array
            if (num == target) {
                found = true;
                break;          // stop loop if found
            }
        }

        if (found) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }

    }
}
