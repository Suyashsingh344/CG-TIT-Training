
package Day3;

import java.util.Scanner;

public class score {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();

        double percentage = (s1 + s2 + s3) / 3.0;
        double grade = percentage / 10;

        if (s1 < 40 || s2 < 40 || s3 < 40) {
            System.out.println("Fail");
        }
        else if (grade >= 8.5 && s1 >= 50 && s2 >= 50 && s3 >= 50) {
            System.out.println("First Division with Distinction");
        }
        else if (grade >= 6.0) {
            System.out.println("First Division");
        }
        else if (grade >= 4.0) {
            System.out.println("Pass");
        }
        else {
            System.out.println("Fail");
        }

        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);

        sc.close();
    }
}

