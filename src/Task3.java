import java.awt.geom.Area;
import java.util.ArrayList;
import java.util.Scanner;

class Rectangle{
    int w;
    int h;
    public Rectangle(int w,int h){
        this.w = w;
        this.h = h;
    }
    public int area(){

        return this.w * this.h;
    }
}
public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Rectangle> rectangles = new ArrayList<>();
        for(int i = 0;i<n;i++){
            rectangles.add(new Rectangle (in.nextInt(),in.nextInt()));
        }
        for(Rectangle a:rectangles){
            System.out.println(a.area());
        }

    }
}
