import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
public class ScoreFileRead {
    public static void main(String[] args) {
        try{
            List<String> lines = Files.readAllLines(Path.of("scores.txt"));
            for(String line:lines){
                System.out.println(line);
            }
            System.out.println(lines.size());
        }catch(IOException e){
            System.out.println("打印失败"+e.getMessage());
        }
        System.out.println("打印成功");
    }
}
