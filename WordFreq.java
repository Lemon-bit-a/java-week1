import java.util.HashMap;
import java.util.Scanner;
public class WordFreq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一句话");
        String s = sc.nextLine();
        HashMap<String,Integer>freq = new HashMap<>();
        String[] words =s.trim().split("\\s+");
        for(String word:words){
            if(freq.containsKey(word)){
                freq.put(word,freq.get(word)+1);
            }
            else{
                freq.put(word,1);
            }
        }
        for(String word:freq.keySet()){
            System.out.println(word+freq.get(word));
        } 
        sc.close();
    }
}
