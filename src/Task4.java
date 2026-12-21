import java.util.ArrayList;
import java.util.Scanner;

class Temperature{
    String city;
    int val;
    public Temperature(String c, int v){
        this.city = c;
        this.val = v;
    }
    public int getTemp(){
       return  this.val;
    }

    @Override
    public String toString() {
        return city + " " + val;
    }
}
public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        ArrayList<Temperature> tmps = new ArrayList<>();
        for(int i=0;i<a;i++){
            String d = in.next();
            int v = in.nextInt();
            tmps.add(new Temperature(d,v));
        }
        int max = tmps.get(0).getTemp();
        for(Temperature d:tmps){
            if(d.getTemp() > max){
                max = d.getTemp();
            }
        }
        for(Temperature d:tmps){
            if(d.getTemp() == max){

                System.out.println(d.toString());
            }
        }

    }
}
