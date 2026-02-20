//3️⃣ Method to count even numbers
package DSA.DAY4;

public class MethodToCountEvenNumbers {
    public static void main(String[] args) {
        int arr[]= {1,2,3,4,5};
        int res= evenNum(arr);
        System.out.println(res);

    }
    static int evenNum(int arr[])
    {
        int count=0;
        for(int num:arr)
        {
            if(num %2==0)
            {
                count++;
            }
        }
        return count;
    }
}
