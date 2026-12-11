import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;

public class ScoreLevel {
    public static void main(String[] args) {
        HashMap<String,Integer>scores = new HashMap<>();
        try{
            List<String>lines = Files.readAllLines(Path.of("scores.txt"));
            for(String line:lines){
                String[]parts = line.split(":");
                String name = parts[0].trim();
                int score = Integer.parseInt(parts[1].trim());
                scores.put(name,score);
            }
        }catch(IOException e){
            System.out.println("打开失败"+e.getMessage());
        }
        int A=0,B=0,C=0,D=0;
        for(String key:scores.keySet()){
            int s = scores.get(key);
            if(s>=90){
                A+=1;
                System.out.println(key+"A");
            }
            else if(s>=80){
                B+=1;
                System.out.println(key+"B");
            }
            else if(s>=60){
                C+=1;
                System.out.println(key+"C");
            }
            else{
                D+=1;
                System.out.println(key+"不及格");
            }
        }
        System.out.println("优秀人数:"+A);
        System.out.println("良好人数:"+B);
        System.out.println("及格人数:"+C);
        System.out.println("不及格人数:"+D);
    }
}
