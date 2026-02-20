// 6️⃣ Sum of Even Elements

// Calculate the sum of all even numbers in the array.
package DSA.DAY3;

public class SumofEvenElements {
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        int sum=0;
        for(int num: arr)
        {
            if(num%2==0)
            {
               sum+=num;
            }
        }
        System.out.println(sum);
    }
}
