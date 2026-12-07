import java.util.Scanner;

public class Pages {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = in.nextInt();

        int pages = 100 - age;

        System.out.println(age + "-year olds should read at least "
                + pages + " pages before giving up on a book.");
    }
}
