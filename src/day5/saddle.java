package day5;

import java.util.Scanner;

public class saddle {
    static void main() {
        Scanner sc = new Scanner(System.in);

            int[][] a = new int[3][3];

            // Input
            for(int i=0; i<3; i++) {
                for(int j=0; j<3; j++) {
                    a[i][j] = sc.nextInt();
                }
            }

            // Find saddle point
            for(int i=0; i<3; i++) {

                int min = a[i][0];
                int col = 0;

                // Find row minimum
                for(int j=0; j<3; j++) {
                    if(a[i][j] < min) {
                        min = a[i][j];
                        col = j;
                    }
                }

                // Check column maximum
                boolean flag = true;

                for(int k=0; k<3; k++) {
                    if(a[k][col] > min) {
                        flag = false;
                        break;
                    }
                }

                if(flag) {
                    System.out.println("Saddle Point: " + min +
                            " at (Row " + (i+1) + ", Col " + (col+1) + ")");
                    return;
                }
            }

            System.out.println("No Saddle Point Found");

            sc.close();
        }
    }

