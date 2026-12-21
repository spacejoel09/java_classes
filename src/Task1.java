import java.util.ArrayList;
import java.util.Scanner;

class Student{
    String name;
    String surname;
    int grade;
    public  Student(String name,String surname,int grade){
        this.name = name;
        this.surname = surname;
        this.grade = grade;
    }
}
public class Task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Student> students = new ArrayList<>();
        for(int i =0;i<n;i++){
            String name = in.next();
            String surname = in.next();
            int grade = in.nextInt();
            students.add(new Student(name,surname,grade));
        }
        for(Student s:students){
            if(s.grade > 75){
                System.out.println(s.name + " " + s.surname + " " + s.grade);
            }
        }

    }
}
