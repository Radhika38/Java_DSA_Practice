package DSA.DAY8;

public class SecondLargest {
    public static void main(String[] args) {
        int arr[]= {10,5,8,24,2};
        int largest= arr[0];
        int second=arr[0];

        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>largest)
            {
                second= largest;
                largest= arr[i];
            }
            else if(arr[i]>second && arr[i] != largest )
            {
                second= arr[i];
            }
        }
        System.out.println("Second Largest Element::"+ second);
    }
}
