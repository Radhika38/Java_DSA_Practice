package DSA.DAY6;

public class CountWordsInSentence {
   public static void main(String[] args) {
     String s = "I will be Successfull";

    int count = 1;
    for(int i=0;i<s.length();i++)
    {
        if(s.charAt(i)==' ')
        {
            count++;
        }
    }
    System.out.println(count);
   }
}
