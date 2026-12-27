package day5;

import java.util.Scanner;

public class Grid {
    static void main() {

                Scanner sc = new Scanner(System.in);

                int[][] a = new int[3][3];

                for(int i=0; i<3; i++)
                    for(int j=0; j<3; j++)
                        a[i][j] = sc.nextInt();

                int top = 0, bottom = 2;
                int left = 0, right = 2;

                while(top <= bottom && left <= right) {

                    for(int i=left; i<=right; i++)
                        System.out.print(a[top][i] + " ");
                    top++;

                    for(int i=top; i<=bottom; i++)
                        System.out.print(a[i][right] + " ");
                    right--;

                    for(int i=right; i>=left; i--)
                        System.out.print(a[bottom][i] + " ");
                    bottom--;

                    for(int i=bottom; i>=top; i--)
                        System.out.print(a[i][left] + " ");
                    left++;
                }
            }
        }

