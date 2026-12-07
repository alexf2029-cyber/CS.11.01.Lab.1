import java.util.Scanner;

public class Dateable {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = in.nextInt();

        int youngest = 7 + (age / 2);

        System.out.println(age + "-year olds should date somebody who is at least "
                + youngest + " years old.");
    }
}
