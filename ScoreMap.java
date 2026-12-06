import java.util.HashMap;
public class ScoreMap {
    public static void main(String[] args) {
        HashMap<String,Integer> scores = new HashMap<>();
        scores.put("wzn",70);
        scores.put("zye",90);
        scores.put("jsy",88);
        System.out.println(scores.size());
        System.out.println(scores.get("wzn"));;
        System.out.println(scores.get("yzk"));;
        for(String name :scores.keySet()){
            System.out.println(name+":"+scores.get(name));
        }
        scores.remove("jsy");
        System.out.println(scores.size());
        for(String name :scores.keySet()){
            System.out.println(name+":"+scores.get(name));
        }
    }
}
