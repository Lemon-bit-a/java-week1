import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
public class ScoreStats {
    public static void main(String[] args) {
        HashMap<String,Integer>scores = new HashMap<>();
        try{
            List<String>lines = Files.readAllLines(Path.of("scores.txt"));
            for(String line:lines){
                String [] parts = line.split(":");
                String name = parts[0].trim();
                int score = Integer.parseInt(parts[1].trim());
                scores.put(name, score);
            }
        }catch(IOException e){
            System.out.println("打印失败"+e.getMessage());
        }
        int total = 0;
        int max = 0;
        for(String key:scores.keySet()){
           int s = scores.get(key);
           total +=s;
           if(s>max){
            max = s;
           }
        }
        System.out.println((double) total/scores.size());
        System.out.println(max);
    }
}
