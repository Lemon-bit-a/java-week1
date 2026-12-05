import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请你输入字符:");
        String s =sc.nextLine();
        if(isPalindrome(s)){
            System.out.println("是回文");
        }
        else{
            System.out.println("不是回文");
        }
        sc.close();
    }
    public static boolean isPalindrome(String s){
        String lower = s.toLowerCase();
        for(int i = 0,j = lower.length()-1;i<j;i++,j--){
            if(lower.charAt(i)!=lower.charAt(j)){
                return false;
            }
        }
        return true;
    }
}
