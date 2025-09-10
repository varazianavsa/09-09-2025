import java.util.Scanner;

public class tinngi {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Input nilai:");
        int tinngi = in.nextInt();

        System.out.println("tinngi : " + tinngi);
        if (tinngi >= 180) {
            System.out.println("tinngi");
        } else {
            System.out.println("kurang tinngi");
        }

        if (tinngi >= 180) {
            System.out.println("Sangat baik");
        } else if (tinngi >= 175) {
            System.out.println("Baik");
        } else if (tinngi >= 170) {
            System.out.println("kurang");
        } else {

            in.close();
        }

    }
}
