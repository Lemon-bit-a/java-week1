import java.util.Scanner;
public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入字符:");
        String s = sc.nextLine();
        new StringBuilder(s).reverse().toString();
        System.out.println(new StringBuilder(s).reverse().toString());
        sc.close();
    }
}
