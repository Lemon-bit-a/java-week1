import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;

public class ScoreFileToMap {
    public static void main(String[] args) {
        HashMap<String,Integer>scores = new HashMap<>();
        try{
            List<String>lines = Files.readAllLines(Path.of("scores.txt"));
            for(String line : lines){
                String [] parts = line.split(":");
                String name = parts[0].trim();
                int score =Integer.parseInt(parts[1].trim());
                scores.put(name, score);
                }
            }catch(IOException e){
                System.out.println("读取失败"+e.getMessage());
            }
            System.out.println(scores.size());
            System.out.println(scores.get("wzn"));
            for(String key:scores.keySet()){
                System.out.println("name: " + key + ", score: " + scores.get(key));
            }
        
    }
}