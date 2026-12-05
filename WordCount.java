import java.util.Scanner;
public class WordCount {
    public static void main(String[] args) {
        System.out.println("请输入字符:");
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] word = s.trim().split("\\s+");
        System.out.println("数组长度是："+word.length);
        sc.close();
    }
}
