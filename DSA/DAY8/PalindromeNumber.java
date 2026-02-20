package DSA.DAY8;

public class PalindromeNumber {
    public static void main(String[] args) {
        int num=121;
        int original =num;
        int rev=0;

        while(num!=0)
        {
            int digit = num %10;
            rev = rev*10+digit;
            num= num/10;
        }

        if(rev== original)
        {
            System.out.println("Num is palindrome!");
        }
        else
        {
            System.out.println("Num is not palindrome!!");
        }
    }
}
