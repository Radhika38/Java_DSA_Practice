// 1️⃣ Method to return sum of array

package DSA.DAY4;

public class MethodToReturnSumArray {
    public static void main(String[] args) {
        int arr[]= {10,20,30,40};
        int res = sumArray(arr);

        System.out.println(res);
    }
    static int sumArray(int arr[])
    {
        int sum=0;
        for(int num:arr)
        {
            sum+=num;
        }
        return sum;
    }
}
