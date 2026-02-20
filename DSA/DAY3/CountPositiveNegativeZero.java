// 8️⃣ Count Positive, Negative, and Zero

// Count how many:

// Positive numbers

// Negative numbers

// Zeros

// are present in the array.
package DSA.DAY3;

public class CountPositiveNegativeZero {
      public static void main(String[] args) {
        int arr[] = {2, -5, 0, 10, -3, 0, 7};
        
        int positive = 0;
        int negative = 0;
        int zero = 0;

        for (int num : arr) {
            if (num > 0) {
                positive++;
            } else if (num < 0) {
                negative++;
            } else {
                zero++;
            }
        }

        System.out.println("Positive numbers = " + positive);
        System.out.println("Negative numbers = " + negative);
        System.out.println("Zeros = " + zero);
    }
}
