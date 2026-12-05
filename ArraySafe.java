import java.util.Scanner;
public class ArraySafe {
    public static void main(String[] args) {
        int[] scores={80,90,70,85,95};
        Scanner sc =new Scanner(System.in);
        System.out.println("请输入下标（0-4）:");
        String idxstr = sc.nextLine();
        try{
            int index = Integer.parseInt(idxstr);
            System.out.println(scores[index]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("下标超出范围，只能是0-4！");
        }catch(NumberFormatException e){
            System.out.println("请输入数字！");
        }
        System.out.println("正常运行");
        sc.close();
    }
}
