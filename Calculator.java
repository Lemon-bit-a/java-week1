import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入第一个数字:");
        double a = sc.nextDouble();
        System.out.print("请输入第二个数字:");
        double b = sc.nextDouble();
        System.out.print("请输入运算符+-*/:");
        char op = sc.next().charAt(0);
        double result = 0;
        switch(op){
            case '+':
                result = a+b;
                break;
            case '-':
                result = a-b;
                break;
            case '*':
                result = a*b;
                break;
            case '/':
                if (b==0) {
                     System.out.println("除数不能为0");
                     return;   
                }
                result = a/b;
                break;
            default:
                System.out.println("暂时不支持这个运算");
                return;
        }
        System.out.println(a + " " + op + " " + b + " = " + result);
        sc.close();
    }
}
