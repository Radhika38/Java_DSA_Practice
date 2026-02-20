// Find Largest Element

// Write a program to:

// Find the maximum element in an array
package DSA.DAY2;

public class LargestElement {
    public static void main(String[] args) {
        int arr[] = {2,60,300,4,5};
        int max = arr[0];

        for(int i =0;i<arr.length;i++)
        {
            if(arr[i]>max)
                max = arr[i];
        }
        System.out.println(max);
    }
}
