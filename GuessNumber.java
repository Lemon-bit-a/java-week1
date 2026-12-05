import java.util.Scanner;
import java.util.Random;
public class GuessNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int answer = r.nextInt(100)+1;
        int count = 0;
        while (true) {
            System.out.print("请输入1-100的随机数字:");
            int guess = sc.nextInt();
            count++;
            if(guess>answer){
                System.out.println("大了");
            }
            else if(guess<answer){
                System.out.println("小了");
            }
            else{
                System.out.println("猜对了，你一共猜了"+count+"次");
                break;
            }
        }
        sc.close();
    }
}
