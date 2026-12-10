import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
public class PassList {
    public static void main(String[] args) {
        HashMap<String,Integer>scores = new HashMap<>();
        try{
            List<String>lines = Files.readAllLines(Path.of("scores.txt"));
            for(String line:lines){
                String [] parts = line.split(":");
                String name = parts[0].trim();
                int score = Integer.parseInt(parts[1].trim());
                scores.put(name,score);
            }
        }catch(IOException e){
            System.out.println("运行失败"+e.getMessage());
        }
        int g_total = 0;
        int b_total = 0;
        int miniScore = 100;
        String miniName = " ";
        List<String>b_List = new ArrayList<>();
        for(String key:scores.keySet()){
            int n = scores.get(key);
            if(n<60){
                b_total+=1;
                b_List.add(key);
            }
            else{
                g_total+=1;
            }
            if(n<miniScore){
                    miniScore = n;
                    miniName =key;
                }
        }
        System.out.println(scores.size());
        System.out.println(g_total);
        System.out.println(b_total);
        if(b_List.isEmpty()){
            System.out.println("无");
        }
        else{
            for(String s:b_List){
                System.out.println(s);
            }
        }
        System.out.println(miniName + miniScore);
    }
}