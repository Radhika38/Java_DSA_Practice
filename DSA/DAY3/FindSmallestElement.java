// 3️⃣ Find Smallest Element

// Find the minimum element in an array.

// 📌 Hint: assume first element is smallest.
package DSA.DAY3;

public class FindSmallestElement {
    public static void main(String[] args) {
        int arr[]= {200,1,60,80};
        int smallest= arr[0];

        for(int num:arr)
        {
            if(num<smallest)
            {
                smallest= num;
            }
        }
        System.out.println(smallest);
    }
}
