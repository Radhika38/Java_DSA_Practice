// 9️⃣ Check Sorted Array

// Check whether the array is sorted in ascending order.

// 📌 Example:
// {1, 2, 3, 5} → Sorted
// {3, 1, 4} → Not sorted
package DSA.DAY3;

public class CheckSortedArray {
    public static void main(String[] args) {
        int arr[]={3, 1, 4}  ;
    boolean isSorted= true;
    
    for(int i=0;i<arr.length-1;i++)
    {
        if(arr[i]>arr[i+1])
        {
            isSorted = false;
            break;
        }
    }

    if (isSorted) {
            System.out.println("Array is sorted");
        } else {
            System.out.println("Array is not sorted");
        }
    }

}
