import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public class ScoreFileWrite {
    public static void main(String[] args) {
        String content = "zye:90\njsy:88\nwzn:70\n";
        try{
            Files.writeString(Path.of("scores.txt"), content);
        }catch(IOException e){
            System.out.println("打印失败"+e.getMessage());
        }
        System.out.println("打印成功");

    }
}
