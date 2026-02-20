// 2️⃣ Factorial using recursion
package DSA.DAY7;

public class FactorialRecursion {
    static int Fact(int n)
    {
        if(n==0 || n==1)
            return 1;

        return n* Fact(n-1);
    }

    public static void main(String[] args) {
        int result = Fact(5);
        System.out.println("Factorial::"+ result);
    }
}
