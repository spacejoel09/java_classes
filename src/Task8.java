import java.util.Scanner;

class Fraction{
    int x;
    int y;
    Fraction(int x,int y){
        this.x = x;
        this.y = y;
    }
    public Fraction add(Fraction other){
        int newDim = this.x * other.y + other.x * this.y;
        int newDom = this.y * other.y;
        int cmn = gcd(Math.abs(newDim), Math.abs(newDom));
        return new Fraction (newDim / cmn, newDom / cmn);
    }
    private int gcd(int x,int y){
        while(y !=0){
            int tmp = y;
            y = x % y;
            x = tmp;
        }
        return x;
    }

    @Override
    public String toString() {
        return this.x + "/" + this.y;
    }
}
public class Task8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Fraction f1 = new Fraction(in.nextInt(), in.nextInt());
        Fraction f2 = new Fraction(in.nextInt(), in.nextInt());
        Fraction result = f1.add(f2);
        System.out.println(result);
    }
}
