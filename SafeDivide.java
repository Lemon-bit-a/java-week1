import java.util.Scanner;
public class SafeDivide {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数:");
        String astr =sc.nextLine();
        System.out.println("请输入第二个数:");
        String bstr =sc.nextLine();
        try{
            int a=Integer.parseInt(astr);
            int b=Integer.parseInt(bstr);
            int result = a/b;
            System.out.println(result);
        }catch(NumberFormatException a){
            System.out.println("输入的不是数字");
        }catch(ArithmeticException b){
            System.out.println("除数不能为0");
        }
        System.out.println("程序正常结束!");
        sc.close();
    }
}
