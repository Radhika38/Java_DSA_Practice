//Convert String to Uppercase (Without inbuilt method)
package DSA.DAY6;

public class StringToUppercase {
    public static void main(String[] args) {
        String s= "radhika";
        String result=" ";

        for(int i=0;i<s.length();i++)
        {
            char ch= s.charAt(i);

            if(ch >= 'a' && ch<='z')
            {
                ch= (char)(ch-32);
            }
            result=result+ch;
        }
        System.out.println(result);
    }
}
