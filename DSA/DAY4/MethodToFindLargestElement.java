//2️⃣ Method to find largest element
package DSA.DAY4;

public class MethodToFindLargestElement {
    public static void main(String[] args) {
        int arr[]= {2,4,69,1};
        int result= large(arr);
        System.out.println(result);
    }

    static int large(int arr[])
    {
        int max = arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(max < arr[i])
            {
                max= arr[i];
            }
        }
        return max;
    }

}
