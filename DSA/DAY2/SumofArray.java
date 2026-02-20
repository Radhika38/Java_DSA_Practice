// 2️⃣ Sum of Array

// Write a program to:

// Find the sum of all elements in an array
package DSA.DAY2;

public class SumofArray {
    public static void main(String[] args) {
        int arr[]= {2,3,4,5};
        int sum =0;

        for(int i=0;i<arr.length;i++)
        {
            sum= arr[i]+sum;
        }
        System.out.println(sum);
    }
}
