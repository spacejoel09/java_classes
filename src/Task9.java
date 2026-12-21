import java.util.ArrayList;
import java.util.Scanner;

class Employee{
    String name;
    int salary;

    Employee(String x, int y){
        this.name = x;
        this.salary = y;
    }
    @Override
    public String toString() {
        return name + " " + salary;
    }
}
public class Task9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Employee[] employees = new Employee[n];
        int sm =0;
        for(int i=0;i<n;i++){
            String name = in.next();
            int salary = in.nextInt();
            employees[i] = new Employee(name,salary);
            sm +=salary;
        }
        double avg = sm / n;
        for(int i=0;i<n;i++){
            if(employees[i].salary >avg){
                System.out.println(employees[i].name);
            }
        }

    }
}
