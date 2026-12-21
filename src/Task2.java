import java.util.Locale;
import java.util.Scanner;

class Point{
    double x;
    double y;
    public Point(double x,double y){
        this.x = x;
        this.y = y;
    }
    public double Distance(Point p){
        double dx =  this.x - p.x;
        double dy =  this.y - p.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
public class Task2 {
    public  static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);
        Point p1 = new Point(in.nextDouble(), in.nextDouble());
        Point p2 = new Point(in.nextDouble(),in.nextDouble());
        double distance = p1.Distance(p2);
        System.out.printf("%.2f" ,distance);
    }
}
