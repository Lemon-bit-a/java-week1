import java.util.ArrayList;
public class StudentList {
    public static void main(String[] args) {
        ArrayList<Student>list = new ArrayList<>();
        Student s1 = new Student("zye", 22, 90);
        list.add(s1);
        Student s2 = new Student("jsy", 22, 88);
        list.add(s2);
        Student s3 = new Student("wzn", 22, 70);
        list.add(s3);
        System.out.println(list.size());
        for(Student s:list){
            s.introduce();
        }
        list.remove(1);
        System.out.println(list.size());
        for(Student s:list){
            s.introduce();
        }
    }
}
