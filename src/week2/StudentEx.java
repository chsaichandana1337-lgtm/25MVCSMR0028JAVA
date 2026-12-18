package week2;
class Student{
    int id;
    String name;

    public Student(int id,String name){
        this.id=id;
        this.name=name;
    }
}
public class StudentEx{
    public static void min(String[] args){
        Student obj = new Student(1,"chandana");
        System.out.println(obj.id);
        System.out.println(obj.name);
    }
}
