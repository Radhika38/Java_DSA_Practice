// 3️⃣ Count Elements

// Write a program to:

// Count how many elements are present in an array
// 📌 Do NOT use length directly for logic explanation — explain why it is O(1).
package DSA.DAY2;

public class CountElements {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8};
        int count= 0;

        for(int i: arr)
        {
            count++;
        }
        System.out.println(count);
    }
}
