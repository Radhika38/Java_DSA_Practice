// 2️⃣ Count Odd Numbers

// Write a program to count odd elements in an array.
package DSA.DAY3;

public class CountOddNumbers {
    public static void main(String[] args) {
        int arr[]= {1,2,4,5,6};
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%2!=0)
            {
                count++;
            }
        }
        System.out.println(count);
    }
}
