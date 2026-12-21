import java.util.Scanner;

class Circle{
    double circ;
    Circle(double a){
        this.circ = a;
    }
    public double radius(){
       return (circ * circ) * Math.PI;
    }
    public double circumFerence(){
       return 2 * Math.PI * circ;

    }

}
public class Task6 {
     static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double a = in.nextDouble();
        for(int i = 0;i<a;i++){
           int r = in.nextInt();
           Circle circle = new Circle(r);
            System.out.printf("%.2f %.2f%n",circle.radius(), circle.circumFerence());
        }
    }
}
