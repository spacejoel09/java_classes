import java.util.Scanner;

class Book{
    String author;
    String title;
    int year;
    Book(String x,String y, int z){
        this.author = x;
        this.title = y;
        this.year = z;
    }

    @Override
    public String toString() {
        return  author + " " + title + " " + year;
    }
}
public class Task10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.nextLine();
        Book[] books = new Book[n];
        for(int i =0 ;i<n;i++){
            String a = in.nextLine().trim();
            int lastS = a.lastIndexOf(" ");
            int year = Integer.parseInt(a.substring(lastS +1));
            String withoutYear = a.substring(0, lastS).trim();
            int prevSpace = withoutYear.lastIndexOf(' ');
            String author = withoutYear.substring(prevSpace + 1);
            String title = withoutYear.substring(0, prevSpace).trim();
            books[i] = new Book(title,author,year);
        }
        for(int i =0;i<n;i++){
            if(books[i].year > 2000){
                System.out.println(books[i]);
            }
        }
    }
}
