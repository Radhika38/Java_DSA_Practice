// 1️⃣ Count Even Numbers

// Given an array, count how many even numbers are present.

// 📌 Example:
// {1, 2, 4, 5, 6} → Output: 3
package DSA.DAY3;
public class CountEvenNumbers {
    public static void main(String[] args)
    {
        int arr[]= {1,2,4,5,6};
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%2==0)
            {
                count++;
            }
        }
        System.out.println(count);
    }
}
