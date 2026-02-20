// 4️⃣ Find Largest Element

// Find the maximum element in an array.
package DSA.DAY3;

public class FindLargestElement {
    public static void main(String[] args) {
        int arr[]={20,600,3,45,67};
        int max= arr[0];

        for(int num:arr)
        {
            if(num>max)
            {
                max= num;
            }
        }
        System.out.println(max);
    }
}
