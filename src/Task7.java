import java.util.Scanner;

class Student1 {
    String name;
    int mathScore;
    int physicsScore;
    int chemistryScore;


    Student1(String n, int m, int p, int c) {
        this.name = n;
        this.mathScore = m;
        this.physicsScore = p;
        this.chemistryScore = c;
    }

    public int avg() {
        return (this.mathScore + this.physicsScore + this.chemistryScore) / 3;
    }

    public boolean hasP() {
        if (this.mathScore >= 50 && this.physicsScore >= 50 && this.chemistryScore >= 50) {
            return true;
        } else return false;
    }

    @Override
    public String toString() {
        return this.name + " " + avg();
    }
}
public class Task7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        for(int i =0 ;i<a;i++){
            String n = in.next();
            int m = in.nextInt();
            int p = in.nextInt();
            int c = in.nextInt();
            Student1 student1 = new Student1(n,m,p,c);
            if(student1.hasP()){
                System.out.println(student1);
            }

        }
    }
}
