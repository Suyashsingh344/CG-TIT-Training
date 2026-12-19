package Day1;

import java.util.Scanner;

public class Clockangle {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter Minute: ");
        int minute = sc.nextInt();

        double Hourangle = (hour % 12) * 30 + minute * 0.5;
        double minangle = minute * 6;
        double angle = Math.abs(Hourangle - minangle);
        if (angle > 180) {
            angle = 360 - angle;
        } else {
            System.out.println(angle);
        }
    }
}
